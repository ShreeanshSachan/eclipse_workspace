package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Module;
import com.exception.InvalidModuleException;
import com.repository.ModuleRepository;

@Service
public class ModuleServiceImpl implements IModuleService {

    // Provide necessary Annotation
	@Autowired
    private ModuleRepository moduleRepository;

	
    public Module addModule(Module module) {
    	
    	return moduleRepository.save(module);
        
    }

  
    public Module updateModuleFee(String moduleId, double moduleFee) throws InvalidModuleException {
    	Module m = moduleRepository.findById(moduleId).orElse(null);
    	if( m == null) {
    		throw new InvalidModuleException("Module not found with id: "+moduleId);
    	}
    	m.setModuleFee(moduleFee);
        return null;
    }

  
    public Module viewModuleById(String moduleId) throws InvalidModuleException {
        
	return null;
    }
 
    public List<Module> viewAllModules() {
        
	return null;
    }

  
    public Module deleteModule(String moduleId) throws InvalidModuleException {
      
	return null;
    }

}
