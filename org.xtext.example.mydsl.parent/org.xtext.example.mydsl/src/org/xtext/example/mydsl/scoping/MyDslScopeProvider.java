package org.xtext.example.mydsl.scoping;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.xtext.naming.QualifiedName;
import org.eclipse.xtext.scoping.IScope;
import org.eclipse.xtext.scoping.Scopes;
import org.xtext.example.mydsl.myDsl.*;

public class MyDslScopeProvider extends AbstractMyDslScopeProvider {

    @Override
    public IScope getScope(EObject context, EReference reference) {
        // Handle all EntityDef references generically
        if (reference == MyDslPackage.Literals.ENTITY_STATE_STEP__ENTITY_STATE_STEP ||    // Given the <entity> is ...
            reference == MyDslPackage.Literals.PROPERTY_STATE_STEP__ENTITY_PROP_STATE_STEP || // Property of the <entity>
            reference == MyDslPackage.Literals.ACTION_STEP_PREFIX__ENTITY_ACT_STEP ||     // When the <entity> <action>
            reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP1__ENTITY1 ||        // ... the <entity> (to ...)
            reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP1__ENTITY2) {        // ... to the <entity>
            return getEntityScope(context);
        } 
        // Other specific scopes
        else if (reference == MyDslPackage.Literals.PROPERTY_STATE_STEP__PROPERTY) {
            return getPropertyScope(context);
        } else if (reference == MyDslPackage.Literals.ENTITY_STATE_STEP__STATE) {
            return getStateScope(context);
        } else if (reference == MyDslPackage.Literals.ACTION_STEP_PREFIX__ACTION) {
            return getActionScope(context);
        } else if (reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP1__PROPERTY1) {
            return getFilteredPropertyScopeCompActStep1(context);
        } else if (reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP2__PROPERTY) {
            return getFilteredPropertyScopeCompActStep2(context);
        } else if (reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP2__PROPERTY2) {
            return getFilteredPropertyScopeCompActStep2(context);
        }
        return super.getScope(context, reference);
    }

    // Generic scope for all EntityDef references
    private IScope getEntityScope(EObject context) {
        EObject root = context.eResource().getContents().get(0);
        if (root instanceof Model) {
            Model model = (Model) root;
            return Scopes.scopeFor(model.getEntities(), 
                entity -> QualifiedName.create(entity.getName()), // Use simple name only
                IScope.NULLSCOPE);
        }
        return IScope.NULLSCOPE;
    }

    // Scope for properties
    private IScope getPropertyScope(EObject context) {
        EObject root = context.eResource().getContents().get(0);
        if (root instanceof Model) {
            Model model = (Model) root;
            List<PropertyDef> allProperties = new ArrayList<>();
            for (EntityDef entity : model.getEntities()) {
                allProperties.addAll(entity.getProperties());
            }
            return Scopes.scopeFor(allProperties);
        }
        return IScope.NULLSCOPE;
    }

    // Scope for states
    private IScope getStateScope(EObject context) {
        if (context instanceof EntityStateStep) {
            EntityStateStep entityStateStep = (EntityStateStep) context;
            EntityDef entity = entityStateStep.getEntity_stateStep();
            if (entity != null) {
                return Scopes.scopeFor(entity.getStates());
            }
        }
        return IScope.NULLSCOPE;
    }

    // Scope for actions
    private IScope getActionScope(EObject context) {
        if (context instanceof ActionStepPrefix) {
            ActionStepPrefix actionStepPrefix = (ActionStepPrefix) context;
            EntityDef entity = actionStepPrefix.getEntity_ActStep();
            if (entity != null) {
                return Scopes.scopeFor(entity.getActions());
            }
        }
        return IScope.NULLSCOPE;
    }

    // Filtered scope for properties in ComplementActionStep1
    private IScope getFilteredPropertyScopeCompActStep1(EObject context) {
        if (context instanceof ComplementActionStep1) {
            ComplementActionStep1 complementActionStep1 = (ComplementActionStep1) context;
            ActionStep actionStep = (ActionStep) complementActionStep1.eContainer();
            if (actionStep != null && actionStep.getPrefix() != null) {
                EntityDef entity = actionStep.getPrefix().getEntity_ActStep();
                if (entity != null) {
                    return Scopes.scopeFor(entity.getProperties());
                }
            }
        }
        return IScope.NULLSCOPE;
    }

    // Filtered scope for properties in ComplementActionStep2
    private IScope getFilteredPropertyScopeCompActStep2(EObject context) {
        if (context instanceof ComplementActionStep2) {
            ComplementActionStep2 complementActionStep2 = (ComplementActionStep2) context;
            ActionStep actionStep = (ActionStep) complementActionStep2.eContainer();
            if (actionStep != null && actionStep.getPrefix() != null) {
                EntityDef entity = actionStep.getPrefix().getEntity_ActStep();
                if (entity != null) {
                    return Scopes.scopeFor(entity.getProperties());
                }
            }
        }
        return IScope.NULLSCOPE;
    }
}



/*
package org.xtext.example.mydsl.scoping;
 
import java.util.List;

import java.util.ArrayList;
 
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.xtext.scoping.IScope;
import org.eclipse.xtext.scoping.Scopes;
 
// Adjust the import to your DSL package
import org.xtext.example.mydsl.myDsl.*;  // Replace with your actual DSL package
 
//This class contains custom scoping description.
 
//See https://www.eclipse.org/Xtext/documentation/303_runtime_concepts.html#scoping on how and when to use it.

public class MyDslScopeProvider extends AbstractMyDslScopeProvider {
 
    @Override
    public IScope getScope(EObject context, EReference reference) {
        // Adjust the package literals to match your DSL
        if (reference == MyDslPackage.Literals.PROPERTY_STATE_STEP__PROPERTY) {
            return getPropertyScope(context);
        } else if (reference == MyDslPackage.Literals.ENTITY_STATE_STEP__STATE) {
            return getStateScope(context);
        } else if (reference == MyDslPackage.Literals.PROPERTY_STATE_STEP__ENTITY_PROP_STATE_STEP) {
            return getFilteredEntityScope(context);
        } else if (reference == MyDslPackage.Literals.ACTION_STEP_PREFIX__ACTION) {
            return getActionScope(context);
        } else if (reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP1__PROPERTY1) {
            return getFilteredPropertyScopeCompActStep1(context);
        } else if (reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP2__PROPERTY) {
            return getFilteredPropertyScopeCompActStep2(context);
        } else if (reference == MyDslPackage.Literals.COMPLEMENT_ACTION_STEP2__PROPERTY2) {
            return getFilteredPropertyScopeCompActStep2(context);
        }
        return super.getScope(context, reference);
    }
 
    // Scope for properties
    private IScope getPropertyScope(EObject context) {
        EObject root = context.eResource().getContents().get(0);
        if (root instanceof Model) {
            Model model = (Model) root;
            List<PropertyDef> allProperties = new ArrayList<>();
            for (EntityDef entity : model.getEntities()) {
                allProperties.addAll(entity.getProperties());
            }
            return Scopes.scopeFor(allProperties);
        }
        return IScope.NULLSCOPE;
    }
 
    // Scope for states
    private IScope getStateScope(EObject context) {
        if (context instanceof EntityStateStep) {
            EntityStateStep entityStateStep = (EntityStateStep) context;
            EntityDef entity = entityStateStep.getEntity_stateStep();
            if (entity != null) {
                return Scopes.scopeFor(entity.getStates());
            }
        }
        return IScope.NULLSCOPE;
    }
 
    // Scope for filtered entities
    private IScope getFilteredEntityScope(EObject context) {
        if (context instanceof PropertyStateStep) {
            PropertyStateStep propertyStateStep = (PropertyStateStep) context;
            PropertyDef selectedProperty = propertyStateStep.getProperty();
            EObject root = context.eResource().getContents().get(0);
 
            if (root instanceof Model) {
                Model model = (Model) root;
                List<EntityDef> filteredEntities = new ArrayList<>();
 
                for (EntityDef entity : model.getEntities()) {
                    for (PropertyDef property : entity.getProperties()) {
                        if (property.getName().equals(selectedProperty.getName())) {
                            filteredEntities.add(entity);
                            break;
                        }
                    }
                }
                return Scopes.scopeFor(filteredEntities);
            }
        }
        return IScope.NULLSCOPE;
    }
 
    // Scope for actions
    private IScope getActionScope(EObject context) {
        if (context instanceof ActionStepPrefix) {
            ActionStepPrefix actionStepPrefix = (ActionStepPrefix) context;
            EntityDef entity = actionStepPrefix.getEntity_ActStep();
            if (entity != null) {
                return Scopes.scopeFor(entity.getActions());
            }
        }
        return IScope.NULLSCOPE;
    }
 
    // Filtered scope for properties in ComplementActionStep1
    private IScope getFilteredPropertyScopeCompActStep1(EObject context) {
        if (context instanceof ComplementActionStep1) {
            ComplementActionStep1 complementActionStep1 = (ComplementActionStep1) context;
            ActionStep actionStep = (ActionStep) complementActionStep1.eContainer();
            if (actionStep != null && actionStep.getPrefix() != null) {
                EntityDef entity = actionStep.getPrefix().getEntity_ActStep();
                if (entity != null) {
                    return Scopes.scopeFor(entity.getProperties());
                }
            }
        }
        return IScope.NULLSCOPE;
    }
 
    // Filtered scope for properties in ComplementActionStep2
    private IScope getFilteredPropertyScopeCompActStep2(EObject context) {
        if (context instanceof ComplementActionStep2) {
            ComplementActionStep2 complementActionStep2 = (ComplementActionStep2) context;
            ActionStep actionStep = (ActionStep) complementActionStep2.eContainer();
            if (actionStep != null && actionStep.getPrefix() != null) {
                EntityDef entity = actionStep.getPrefix().getEntity_ActStep();
                if (entity != null) {
                    return Scopes.scopeFor(entity.getProperties());
                }
            }
        }
        return IScope.NULLSCOPE;
    }
}*/
