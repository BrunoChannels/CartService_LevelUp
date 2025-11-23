package com.levelup.backend.web;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.levelup.backend.model.Cart;
import com.levelup.backend.service.CartService;
import com.levelup.backend.web.dto.CartDtos.AddItemRequest;
import com.levelup.backend.web.dto.CartDtos.CartResponse;
import com.levelup.backend.web.dto.CartDtos.ReplaceCartRequest;
import com.levelup.backend.web.dto.CartDtos.UpdateQtyRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
@Tag(name = "Cart", description = "Gestión del carrito de compras")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Obtener carrito", description = "Obtiene o crea el carrito del usuario")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Carrito recuperado",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = CartResponse.class)))
    })
    public CartResponse get(@PathVariable("userId") @Parameter(description = "ID del usuario", example = "1") Long userId) {
        Cart c = service.getOrCreate(userId);
        return CartMappers.toResponse(c);
    }

    @PostMapping("/{userId}/items")
    @Operation(summary = "Agregar ítem", description = "Agrega un producto al carrito del usuario")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Ítem agregado",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = CartResponse.class)))
    })
    public CartResponse addItem(@PathVariable("userId") @Parameter(description = "ID del usuario", example = "1") Long userId,
                                @RequestBody AddItemRequest req) {
        Cart c = service.addItem(userId, req);
        return CartMappers.toResponse(c);
    }

    @PatchMapping("/{userId}/items/{itemId}")
    @Operation(summary = "Actualizar cantidad", description = "Actualiza la cantidad de un ítem del carrito")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Cantidad actualizada",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = CartResponse.class)))
    })
    public CartResponse updateQty(@PathVariable("userId") @Parameter(description = "ID del usuario", example = "1") Long userId,
                                  @PathVariable("itemId") @Parameter(description = "ID del ítem", example = "10") Long itemId,
                                  @RequestBody UpdateQtyRequest req) {
        Cart c = service.updateQty(userId, itemId, req.qty);
        return CartMappers.toResponse(c);
    }

    @DeleteMapping("/{userId}/items/{itemId}")
    @Operation(summary = "Eliminar ítem", description = "Elimina un ítem del carrito")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Ítem eliminado",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = CartResponse.class)))
    })
    public CartResponse removeItem(@PathVariable("userId") @Parameter(description = "ID del usuario", example = "1") Long userId,
                                   @PathVariable("itemId") @Parameter(description = "ID del ítem", example = "10") Long itemId) {
        Cart c = service.removeItem(userId, itemId);
        return CartMappers.toResponse(c);
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "Vaciar carrito", description = "Elimina todos los ítems del carrito del usuario")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Carrito vaciado",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = CartResponse.class)))
    })
    public CartResponse clear(@PathVariable("userId") @Parameter(description = "ID del usuario", example = "1") Long userId) {
        Cart c = service.clear(userId);
        return CartMappers.toResponse(c);
    }

    @PutMapping("/{userId}")
    @Operation(summary = "Reemplazar carrito", description = "Sobrescribe el carrito con los ítems indicados")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Carrito reemplazado",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = CartResponse.class)))
    })
    public CartResponse replace(@PathVariable("userId") @Parameter(description = "ID del usuario", example = "1") Long userId,
                                @RequestBody ReplaceCartRequest req) {
        Cart c = service.replaceCart(userId, req);
        return CartMappers.toResponse(c);
    }
}
