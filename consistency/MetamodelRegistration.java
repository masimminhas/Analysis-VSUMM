package tools.vitruv.methodologisttemplate.consistency;

import org.eclipse.emf.ecore.EPackage;
import tools.vitruv.methodologisttemplate.sysml.SysmlPackage;
import tools.vitruv.methodologisttemplate.rosmetamodel.RosmetamodelPackage;

public class MetamodelRegistration {
    public static void register() {
        EPackage.Registry.INSTANCE.put(SysmlPackage.eNS_URI, SysmlPackage.eINSTANCE);
        EPackage.Registry.INSTANCE.put(RosmetamodelPackage.eNS_URI, RosmetamodelPackage.eINSTANCE);
    }

    public static void main(String[] args) {
        register();
        System.out.println("Metamodels registered successfully.");
    }
}