package productosweb.modelo.dao;

import java.util.List;

import productosweb.modelo.entidades.Producto;



public interface ProductoDao {
	
	Producto findById(long idProducto);
	int insertOne(Producto producto);
	int updateOne(Producto producto);
	int deleteOne(Producto producto);
	int deleteOne(long idProducto);
	List<Producto> findAll();
	List<Producto> findByDescripcionContaining(String cadena);
	

}
