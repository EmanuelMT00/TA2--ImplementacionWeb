package com.empresa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.empresa.entity.DataCatalogo;
import com.empresa.entity.Pais;
import com.empresa.entity.Proveedor;
import com.empresa.repository.DataCatalogoRepository;
import com.empresa.repository.PaisRepository;
import com.empresa.repository.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService {
	
	@Autowired
	private ProveedorRepository proveedorRepository;
	
	@Autowired
	private PaisRepository paisRepository;
	
	@Autowired
	private DataCatalogoRepository dataCatalogoRepository;

	@Override
	@Transactional
	public Proveedor insertaProveedor(Proveedor objProveedor) {
		if (objProveedor.getPais() != null && objProveedor.getPais().getIdPais() > 0) {
			Pais pais = paisRepository.findById(objProveedor.getPais().getIdPais()).orElse(null);
			objProveedor.setPais(pais);
		}
		if (objProveedor.getTipoProveedor() != null && objProveedor.getTipoProveedor().getIdDataCatalogo() > 0) {
			DataCatalogo tipoProveedor = dataCatalogoRepository.findById(objProveedor.getTipoProveedor().getIdDataCatalogo()).orElse(null);
			objProveedor.setTipoProveedor(tipoProveedor);
		}
		return proveedorRepository.save(objProveedor);
	}

	@Override
	@Transactional
	public Proveedor actualizaProveedor(Proveedor objProveedor) {
		if (objProveedor.getPais() != null && objProveedor.getPais().getIdPais() > 0) {
			Pais pais = paisRepository.findById(objProveedor.getPais().getIdPais()).orElse(null);
			objProveedor.setPais(pais);
		}
		if (objProveedor.getTipoProveedor() != null && objProveedor.getTipoProveedor().getIdDataCatalogo() > 0) {
			DataCatalogo tipoProveedor = dataCatalogoRepository.findById(objProveedor.getTipoProveedor().getIdDataCatalogo()).orElse(null);
			objProveedor.setTipoProveedor(tipoProveedor);
		}
		return proveedorRepository.save(objProveedor);
	}

	@Override
	@Transactional
	public void eliminaProveedor(int idProveedor) {
		proveedorRepository.eliminarLogico(idProveedor);
	}

	@Override
	public Proveedor buscaProveedor(int idProveedor) {
		return proveedorRepository.findById(idProveedor).orElse(null);
	}

	@Override
	public List<Proveedor> listaTodos() {
		return proveedorRepository.findAll();
	}

	@Override
	public List<Proveedor> listaPorNombre(String nombre) {
		return proveedorRepository.listaPorNombre(nombre);
	}

}