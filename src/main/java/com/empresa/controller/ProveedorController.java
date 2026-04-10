package com.empresa.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Proveedor;
import com.empresa.service.ProveedorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/rest/proveedor")
@Tag(name = "Proveedor", description = "Operaciones CRUD sobre Proveedor")
public class ProveedorController {

	@Autowired
	private ProveedorService proveedorService;
	
	@PostMapping
	@Operation(summary = "Registrar un nuevo proveedor", description = "Registra un nuevo proveedor en el sistema")
	public ResponseEntity<HashMap<String, Object>> insertaProveedor(@RequestBody Proveedor objProveedor){
		HashMap<String, Object> salida = new HashMap<>();
		
		if (objProveedor.getRazonsocial() == null || objProveedor.getRazonsocial().trim().isEmpty()) {
			salida.put("mensaje", "La razón social es obligatoria");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(salida);
		}
		if (objProveedor.getRuc() == null || objProveedor.getRuc().trim().isEmpty()) {
			salida.put("mensaje", "El RUC es obligatorio");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(salida);
		}
		
		objProveedor.setFechaRegistro(LocalDateTime.now());
		objProveedor.setFechaActualizacion(LocalDateTime.now());
		objProveedor.setEstado(1);
		
		Proveedor objSalida = proveedorService.insertaProveedor(objProveedor);
		salida.put("mensaje", "Proveedor registrado exitosamente");
		salida.put("data", objSalida);
		return ResponseEntity.status(HttpStatus.CREATED).body(salida);
	}
	
	@PutMapping
	@Operation(summary = "Actualizar un proveedor existente", description = "Actualiza la información de un proveedor existente")
	public ResponseEntity<HashMap<String, Object>> actualizaProveedor(@RequestBody Proveedor objProveedor){
		HashMap<String, Object> salida = new HashMap<>();
		
		if (objProveedor.getIdProveedor() == 0) {
			salida.put("mensaje", "El ID del proveedor es obligatorio para actualizar");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(salida);
		}
		if (objProveedor.getRazonsocial() == null || objProveedor.getRazonsocial().trim().isEmpty()) {
			salida.put("mensaje", "La razón social es obligatoria");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(salida);
		}
		if (objProveedor.getRuc() == null || objProveedor.getRuc().trim().isEmpty()) {
			salida.put("mensaje", "El RUC es obligatorio");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(salida);
		}
		
		Proveedor existe = proveedorService.buscaProveedor(objProveedor.getIdProveedor());
		if (existe == null) {
			salida.put("mensaje", "Proveedor no encontrado");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(salida);
		}
		
		objProveedor.setFechaActualizacion(LocalDateTime.now());
		Proveedor objSalida = proveedorService.actualizaProveedor(objProveedor);
		salida.put("mensaje", "Proveedor actualizado exitosamente");
		salida.put("data", objSalida);
		return ResponseEntity.ok(salida);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Eliminar un proveedor", description = "Elimina lógicamente un proveedor del sistema")
	public ResponseEntity<HashMap<String, Object>> eliminaProveedor(
			@Parameter(description = "ID del proveedor a eliminar") @PathVariable int id){
		HashMap<String, Object> salida = new HashMap<>();
		
		Proveedor prov = proveedorService.buscaProveedor(id);
		if (prov == null) {
			salida.put("mensaje", "Proveedor no encontrado con ID: " + id);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(salida);
		}
		
		proveedorService.eliminaProveedor(id);
		salida.put("mensaje", "Proveedor eliminado exitosamente");
		return ResponseEntity.ok(salida);
	}
	
	@GetMapping
	@Operation(summary = "Listar todos los proveedores", description = "Obtiene una lista de todos los proveedores")
	public List<Proveedor> listaTodos() {
		return proveedorService.listaTodos();
	}
	
	@GetMapping("/listaPorNombre/{filtro}")
	@Operation(summary = "Listar proveedores por razón social", description = "Obtiene una lista de proveedores por filtro de razón social")
	public List<Proveedor> listaPorNombre(
			@Parameter(description = "Filtro de búsqueda para la razón social") @PathVariable String filtro) {
		return proveedorService.listaPorNombre(filtro);
	}
	
}