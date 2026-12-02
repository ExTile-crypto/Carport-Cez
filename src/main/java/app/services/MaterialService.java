package app.services;

import app.entities.Material;
import app.exceptions.DatabaseException;
import app.persistence.ConnectionPool;
import app.persistence.MaterialMapper;

import java.util.List;

public class MaterialService {

    private ConnectionPool connectionPool;
    private MaterialMapper materialMapper;

    public MaterialService(ConnectionPool connectionPool){
        this.connectionPool=connectionPool;
        this.materialMapper=new MaterialMapper(connectionPool);

    }
    public List<Material> getAllMaterials() throws DatabaseException {
    return materialMapper.getAllMaterials();
    }

}
