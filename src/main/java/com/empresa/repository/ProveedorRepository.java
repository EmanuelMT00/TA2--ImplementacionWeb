package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.entity.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Integer> {

	public List<Proveedor> findByRazonsocialContaining(String razonsocial);

	@Query("SELECT p FROM Proveedor p WHERE p.razonsocial LIKE %:filtro%")
	public List<Proveedor> listaPorNombre(@Param("filtro") String filtro);

	@Modifying
	@Query("UPDATE Proveedor p SET p.estado = 0 WHERE p.idProveedor = :id")
	public void eliminarLogico(int id);

}