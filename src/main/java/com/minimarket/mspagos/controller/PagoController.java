    package com.minimarket.mspagos.controller;

    import com.minimarket.mspagos.entity.Pago;
    import com.minimarket.mspagos.service.PagoService;
    import lombok.RequiredArgsConstructor;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/api/pagos") // Esta es la ruta que configuramos en el Gateway
    @RequiredArgsConstructor
    public class PagoController {

        private final PagoService pagoService;

        @GetMapping
        public List<Pago> listar() {
            return pagoService.listarTodos();
        }

        @PostMapping
        public Pago crear(@RequestBody Pago pago) {
            return pagoService.guardar(pago);
        }
    }