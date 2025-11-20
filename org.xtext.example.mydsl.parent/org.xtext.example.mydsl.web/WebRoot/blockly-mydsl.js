 /*-----------------------------------------------------------------------------*/
/*
Main Initialization Function: initializeBlockly()
Sets up the Blockly workspace with configuration options like toolbox, scrollbars, trash can, theme, and zoom controls.
*/
function initializeBlockly() {
    console.log("Initializing Blockly...");
    const blocklyDiv = document.getElementById('blockly-editor');
    if (!blocklyDiv) {
        console.error("Blockly div not found!");
        return;
    }

    const workspace = Blockly.inject('blockly-editor', {
        toolbox: createToolbox(),
        scrollbars: true,
        trashcan: true,
        theme: Blockly.Themes.Classic,
        zoom: { controls: true, wheel: true, startScale: 1.0, maxScale: 3.0, minScale: 0.3, scaleSpeed: 1.2 }
    });
    workspace.clear();

    // Define custom blocks with improved connection types for And blocks
    Blockly.defineBlocksWithJsonArray([
        { "type": "model", "message0": "model %1", "args0": [{"type": "field_input", "name": "NAME", "text": "name"}], "colour": 230, "tooltip": "Define a model", "previousStatement": null, "nextStatement": null },
        { "type": "entity", "message0": "entity %1", "args0": [{"type": "field_input", "name": "NAME", "text": "name"}], "message1": "actions: %1", "args1": [{"type": "input_statement", "name": "ACTIONS", "check": "action"}], "message2": "states: %1", "args2": [{"type": "input_statement", "name": "STATES", "check": "state"}], "message3": "properties: %1", "args3": [{"type": "input_statement", "name": "PROPERTIES", "check": "property"}], "previousStatement": null, "nextStatement": null, "colour": 160, "tooltip": "Define an entity" },
        { "type": "action", "message0": "action %1", "args0": [{"type": "field_input", "name": "NAME", "text": "name"}], "previousStatement": "action", "nextStatement": "action", "colour": 120, "tooltip": "Define an action" },
        { "type": "state", "message0": "state %1", "args0": [{"type": "field_input", "name": "NAME", "text": "name"}], "previousStatement": "state", "nextStatement": "state", "colour": 180, "tooltip": "Define a state" },
        { "type": "property", "message0": "property %1", "args0": [{"type": "field_input", "name": "NAME", "text": "name"}], "previousStatement": "property", "nextStatement": "property", "colour": 260, "tooltip": "Define a property" },
        { "type": "scenario", "message0": "Scenario: %1 %2 Given %3 When %4 Then %5", "args0": [{"type": "field_input", "name": "TITLE", "text": "title"}, {"type": "input_dummy"}, {"type": "input_statement", "name": "GIVEN", "check": "GivenSentence"}, {"type": "input_statement", "name": "WHEN", "check": "WhenSentence"}, {"type": "input_statement", "name": "THEN", "check": "ThenSentence"}], "previousStatement": null, "nextStatement": null, "colour": 300, "tooltip": "Define a scenario" },
        
        // Given section blocks with proper statement connections
        { "type": "state_step", "message0": "the %1 \"%2\" is %3", "args0": [{"type": "field_input", "name": "ENTITY", "text": "entity"}, {"type": "field_input", "name": "NAME", "text": "name"}, {"type": "field_input", "name": "STATE", "text": "state"}], "previousStatement": ["GivenSentence", "AndGivenContent"], "nextStatement": "AndGiven", "colour": 290, "tooltip": "Entity state step" },
        
        // FIXED Property state step blocks - Added proper field for property name
        { "type": "property_state_step", "message0": "the property %1 of the %2 \"%3\" is %4 %5", "args0": [
            {"type": "field_input", "name": "PROPERTY", "text": "property"}, 
            {"type": "field_input", "name": "ENTITY", "text": "entity"}, 
            {"type": "field_input", "name": "NAME", "text": "name"}, 
            {"type": "field_dropdown", "name": "COMP", "options": [["", ""], ["equal to", "equal to"], ["greater than", "greater than"], ["less than", "less than"]]}, 
            {"type": "field_input", "name": "VALUE", "text": "value"}
        ], "previousStatement": ["GivenSentence", "AndGivenContent"], "nextStatement": "AndGiven", "colour": 290, "tooltip": "Property state step" },
        
        // When section blocks with proper statement connections
        { "type": "action_simple", "message0": "the %1 \"%2\" %3", "args0": [{"type": "field_input", "name": "ENTITY", "text": "entity"}, {"type": "field_input", "name": "NAME", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "action"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Simple action" },
        { "type": "action_with_object", "message0": "the %1 \"%2\" %3 the %4 \"%5\"", "args0": [{"type": "field_input", "name": "ENTITY1", "text": "entity"}, {"type": "field_input", "name": "NAME1", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "moves"}, {"type": "field_input", "name": "ENTITY2", "text": "entity"}, {"type": "field_input", "name": "NAME2", "text": "name"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Action with object" },
        { "type": "action_complex", "message0": "the %1 \"%2\" %3 the %4 \"%5\" to the %6 \"%7\"", "args0": [{"type": "field_input", "name": "ENTITY1", "text": "entity"}, {"type": "field_input", "name": "NAME1", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "moves"}, {"type": "field_input", "name": "ENTITY2", "text": "entity"}, {"type": "field_input", "name": "NAME2", "text": "name"}, {"type": "field_input", "name": "ENTITY3", "text": "entity"}, {"type": "field_input", "name": "NAME3", "text": "name"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Complex action" },
        { "type": "action_complex_with_speed", "message0": "the %1 \"%2\" %3 the %4 \"%5\" to the %6 \"%7\" with %8 speed", "args0": [{"type": "field_input", "name": "ENTITY1", "text": "entity"}, {"type": "field_input", "name": "NAME1", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "moves"}, {"type": "field_input", "name": "ENTITY2", "text": "entity"}, {"type": "field_input", "name": "NAME2", "text": "name"}, {"type": "field_input", "name": "ENTITY3", "text": "entity"}, {"type": "field_input", "name": "NAME3", "text": "name"}, {"type": "field_input", "name": "SPEED", "text": "value"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Complex action with speed" },
        { "type": "action_with_speed", "message0": "the %1 \"%2\" %3 with %4 speed", "args0": [{"type": "field_input", "name": "ENTITY", "text": "entity"}, {"type": "field_input", "name": "NAME", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "moves"}, {"type": "field_input", "name": "SPEED", "text": "value"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Action with speed" },
        { "type": "action_to_position", "message0": "the %1 \"%2\" %3 to position %4", "args0": [{"type": "field_input", "name": "ENTITY", "text": "entity"}, {"type": "field_input", "name": "NAME", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "moves"}, {"type": "field_input", "name": "POSITION", "text": "POS"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Action to position" },
        { "type": "action_to_position_with_speed", "message0": "the %1 \"%2\" %3 to position %4 with %5 speed", "args0": [{"type": "field_input", "name": "ENTITY", "text": "entity"}, {"type": "field_input", "name": "NAME", "text": "name"}, {"type": "field_input", "name": "ACTION", "text": "moves"}, {"type": "field_input", "name": "POSITION", "text": "POS"}, {"type": "field_input", "name": "SPEED", "text": "value"}], "previousStatement": ["WhenSentence", "AndWhenContent"], "nextStatement": "AndWhen", "colour": 280, "tooltip": "Action to position with speed" },
        
        // Then section blocks with proper statement connections - Also fixed property_state_step_then
        { "type": "state_step_then", "message0": "the %1 \"%2\" is %3", "args0": [{"type": "field_input", "name": "ENTITY", "text": "entity"}, {"type": "field_input", "name": "NAME", "text": "name"}, {"type": "field_input", "name": "STATE", "text": "state"}], "previousStatement": ["ThenSentence", "AndThenContent"], "nextStatement": "AndThen", "colour": 30, "tooltip": "Entity state step for Then" },
        { "type": "property_state_step_then", "message0": "the property %1 of the %2 \"%3\" is %4 %5", "args0": [
            {"type": "field_input", "name": "PROPERTY", "text": "property"}, 
            {"type": "field_input", "name": "ENTITY", "text": "entity"}, 
            {"type": "field_input", "name": "NAME", "text": "name"}, 
            {"type": "field_dropdown", "name": "COMP", "options": [["", ""], ["equal to", "equal to"], ["greater than", "greater than"], ["less than", "less than"]]}, 
            {"type": "field_input", "name": "VALUE", "text": "value"}
        ], "previousStatement": ["ThenSentence", "AndThenContent"], "nextStatement": "AndThen", "colour": 30, "tooltip": "Property state step for Then" },
        
        // And blocks
        { "type": "and_given", "message0": "And %1", "args0": [{"type": "input_statement", "name": "SENTENCE", "check": "AndGivenContent"}], "previousStatement": "AndGiven", "nextStatement": "AndGiven", "colour": 260, "tooltip": "Additional Given sentence" },
        { "type": "and_when", "message0": "And %1", "args0": [{"type": "input_statement", "name": "SENTENCE", "check": "AndWhenContent"}], "previousStatement": "AndWhen", "nextStatement": "AndWhen", "colour": 260, "tooltip": "Additional When sentence" },
        { "type": "and_then", "message0": "And %1", "args0": [{"type": "input_statement", "name": "SENTENCE", "check": "AndThenContent"}], "previousStatement": "AndThen", "nextStatement": "AndThen", "colour": 260, "tooltip": "Additional Then sentence" }
    ]);

	/*********************************************************************'''*/
	
	/*
	Block Definitions
	The code defines custom blocks using Blockly.defineBlocksWithJsonArray():
	*/
    // Define custom generator
    Blockly.MyDsl = new Blockly.Generator('MyDsl');
    Blockly.MyDsl.forBlock['model'] = block => `model ${block.getFieldValue('NAME') || 'unnamed'}`;
    
    // Updated entity code generator that correctly formats actions, states, and properties
    Blockly.MyDsl.forBlock['entity'] = function(block) {
        const name = block.getFieldValue('NAME');
        
        // Get all connected action blocks and extract their names
        let actions = [];
        let actionBlock = block.getInputTargetBlock('ACTIONS');
        while (actionBlock) {
            if (actionBlock.type === 'action') {
                const actionName = actionBlock.getFieldValue('NAME');
                if (actionName) actions.push(actionName);
            }
            actionBlock = actionBlock.getNextBlock();
        }
        
        // Get all connected state blocks and extract their names
        let states = [];
        let stateBlock = block.getInputTargetBlock('STATES');
        while (stateBlock) {
            if (stateBlock.type === 'state') {
                const stateName = stateBlock.getFieldValue('NAME');
                if (stateName) states.push(stateName);
            }
            stateBlock = stateBlock.getNextBlock();
        }
        
        // Get all connected property blocks and extract their names
        let properties = [];
        let propertyBlock = block.getInputTargetBlock('PROPERTIES');
        while (propertyBlock) {
            if (propertyBlock.type === 'property') {
                const propertyName = propertyBlock.getFieldValue('NAME');
                if (propertyName) properties.push(propertyName);
            }
            propertyBlock = propertyBlock.getNextBlock();
        }
        
        // Format the entity definition with comma-separated lists
        let entityDef = `entity ${name} {\n`;
        if (actions.length > 0) entityDef += `    actions: ${actions.join(', ')}\n`;
        if (states.length > 0) entityDef += `    states: ${states.join(', ')}\n`;
        if (properties.length > 0) entityDef += `    properties: ${properties.join(', ')}\n`;
        entityDef += '}';
        
        return entityDef;
    };
    
    Blockly.MyDsl.forBlock['action'] = block => block.getFieldValue('NAME');
    Blockly.MyDsl.forBlock['state'] = block => block.getFieldValue('NAME');
    Blockly.MyDsl.forBlock['property'] = block => block.getFieldValue('NAME');
    
    // Improved scenario code generator that correctly handles And blocks
    Blockly.MyDsl.forBlock['scenario'] = function(block) {
        const title = block.getFieldValue('TITLE') || 'untitled';
        let scenarioDef = `Scenario: "${title}"\n`;
        
        // Process Given section
        const givenBlock = block.getInputTargetBlock('GIVEN');
        if (givenBlock) {
            scenarioDef += `Given ${processScenarioSection(givenBlock)}\n`;
        }
        
        // Process When section
        const whenBlock = block.getInputTargetBlock('WHEN');
        if (whenBlock) {
            scenarioDef += `When ${processScenarioSection(whenBlock)}\n`;
        }
        
        // Process Then section
        const thenBlock = block.getInputTargetBlock('THEN');
        if (thenBlock) {
            scenarioDef += `Then ${processScenarioSection(thenBlock)}\n`;
        }
        
        return scenarioDef;
    };
    
    // Helper function to process scenario sections with And blocks
    function processScenarioSection(startBlock) {
        if (!startBlock) return '';
        
        let lines = [];
        let currentBlock = startBlock;
        let isFirstStatement = true;
        
        while (currentBlock) {
            // Handle the types of And blocks
            if (currentBlock.type === 'and_given' || currentBlock.type === 'and_when' || currentBlock.type === 'and_then') {
                const sentenceBlock = currentBlock.getInputTargetBlock('SENTENCE');
                if (sentenceBlock) {
                    // Get the code for the sentence inside the And block
                    const sentenceCode = Blockly.MyDsl.blockToCode(sentenceBlock);
                    if (sentenceCode) {
                        lines.push(`And ${sentenceCode}`);
                    }
                }
            } else {
                // Normal statement (not an And block)
                const blockCode = Blockly.MyDsl.blockToCode(currentBlock);
                if (blockCode) {
                    if (isFirstStatement) {
                        lines.push(blockCode);
                        isFirstStatement = false;
                    } else {
                        // If it's not the first statement and not already an And, add "And"
                        lines.push(`And ${blockCode}`);
                    }
                }
            }
            
            currentBlock = currentBlock.getNextBlock();
        }
        
        return lines.join('\n');
    }
    
    // Basic sentence blocks - FIXED property steps
    Blockly.MyDsl.forBlock['state_step'] = block => `the ${block.getFieldValue('ENTITY')} "${block.getFieldValue('NAME')}" is ${block.getFieldValue('STATE')}`;
    Blockly.MyDsl.forBlock['state_step_then'] = Blockly.MyDsl.forBlock['state_step'];
    
    // Updated property state step blocks to include "property" in the text output
    Blockly.MyDsl.forBlock['property_state_step'] = block => {
        const property = block.getFieldValue('PROPERTY');
        const entity = block.getFieldValue('ENTITY');
        const name = block.getFieldValue('NAME');
        const comp = block.getFieldValue('COMP');
        const value = block.getFieldValue('VALUE');
        
        return `the property ${property} of the ${entity} "${name}" is ${comp ? comp + ' ' : ''}"${value}"`;
    };
    Blockly.MyDsl.forBlock['property_state_step_then'] = Blockly.MyDsl.forBlock['property_state_step'];
    
    Blockly.MyDsl.forBlock['action_simple'] = block => `the ${block.getFieldValue('ENTITY')} "${block.getFieldValue('NAME')}" ${block.getFieldValue('ACTION')}`;
    Blockly.MyDsl.forBlock['action_with_object'] = block => `the ${block.getFieldValue('ENTITY1')} "${block.getFieldValue('NAME1')}" ${block.getFieldValue('ACTION')} the ${block.getFieldValue('ENTITY2')} "${block.getFieldValue('NAME2')}"`;
    Blockly.MyDsl.forBlock['action_complex'] = block => `the ${block.getFieldValue('ENTITY1')} "${block.getFieldValue('NAME1')}" ${block.getFieldValue('ACTION')} the ${block.getFieldValue('ENTITY2')} "${block.getFieldValue('NAME2')}" to the ${block.getFieldValue('ENTITY3')} "${block.getFieldValue('NAME3')}"`;
    Blockly.MyDsl.forBlock['action_complex_with_speed'] = block => `the ${block.getFieldValue('ENTITY1')} "${block.getFieldValue('NAME1')}" ${block.getFieldValue('ACTION')} the ${block.getFieldValue('ENTITY2')} "${block.getFieldValue('NAME2')}" to the ${block.getFieldValue('ENTITY3')} "${block.getFieldValue('NAME3')}" with "${block.getFieldValue('SPEED')}" speed`;
    Blockly.MyDsl.forBlock['action_with_speed'] = block => `the ${block.getFieldValue('ENTITY')} "${block.getFieldValue('NAME')}" ${block.getFieldValue('ACTION')} with "${block.getFieldValue('SPEED')}" speed`;
    Blockly.MyDsl.forBlock['action_to_position'] = block => `the ${block.getFieldValue('ENTITY')} "${block.getFieldValue('NAME')}" ${block.getFieldValue('ACTION')} to position "${block.getFieldValue('POSITION')}"`;
    Blockly.MyDsl.forBlock['action_to_position_with_speed'] = block => `the ${block.getFieldValue('ENTITY')} "${block.getFieldValue('NAME')}" ${block.getFieldValue('ACTION')} to position "${block.getFieldValue('POSITION')}" with "${block.getFieldValue('SPEED')}" speed`;
    
    // And blocks for each section - These implementations are no longer used directly
    // as they're handled by the processScenarioSection function
    Blockly.MyDsl.forBlock['and_given'] = function(block) {
        const sentenceCode = Blockly.MyDsl.statementToCode(block, 'SENTENCE').trim();
        return `And ${sentenceCode}`;
    };
    
    Blockly.MyDsl.forBlock['and_when'] = function(block) {
        const sentenceCode = Blockly.MyDsl.statementToCode(block, 'SENTENCE').trim();
        return `And ${sentenceCode}`;
    };
    
    Blockly.MyDsl.forBlock['and_then'] = function(block) {
        const sentenceCode = Blockly.MyDsl.statementToCode(block, 'SENTENCE').trim();
        return `And ${sentenceCode}`;
    };

    // Debounce utility
    function debounce(func, wait) {
        let timeout;
        return function (...args) {
            clearTimeout(timeout);
            timeout = setTimeout(() => func.apply(this, args), wait);
        };
    }

    // Track state and sync direction
    let lastTextContent = '';
    let lastBlockContent = '';
    let updatingFromBlocks = false;
    let updatingFromText = false;
    let isUserTyping = false;
    let typingTimer = null;
    let userEditedText = false;
    // Track text editor cursor position
    let lastCursorPosition = null;

    // Update text from blocks
    function updateTextFromBlocks() {
        if (updatingFromText || isUserTyping) return;
        
        updatingFromBlocks = true;
        console.log("Updating text from blocks...");
        const code = generateCodeFromBlocks(workspace);
        
        // Don't override user text with empty content
        if (code.trim() === '' && userEditedText) {
            console.log("Avoiding overwriting user text with empty content");
            updatingFromBlocks = false;
            return;
        }
        
        if (code === lastTextContent) {
            updatingFromBlocks = false;
            return;
        }

        const xtextEditor = document.getElementById('xtext-editor');
        if (xtextEditor && ace) {
            const editor = ace.edit(xtextEditor);
            // Save cursor position
            lastCursorPosition = editor.getCursorPosition();
            const currentContent = editor.getValue();
            
            if (currentContent.trim() !== code.trim()) {
                editor.setValue(code);
                // Restore cursor position if possible
                if (lastCursorPosition) {
                    try {
                        editor.moveCursorToPosition(lastCursorPosition);
                        editor.clearSelection();
                    } catch (e) {
                        console.warn("Could not restore cursor position:", e);
                    }
                }
                lastTextContent = code;
            }
        }
        updatingFromBlocks = false;
    }

    // Generate code from blocks
    function generateCodeFromBlocks(workspace) {
        let code = '';
        const topBlocks = workspace.getTopBlocks(true);
        let currentBlock = topBlocks.find(block => block.type === 'model') || topBlocks[0];
        while (currentBlock) {
            const blockCode = Blockly.MyDsl.blockToCode(currentBlock);
            if (blockCode) code += blockCode + '\n\n';
            currentBlock = currentBlock.getNextBlock();
        }
        return code.trim();
    }

    // Update blocks from text - improved to handle comma-separated lists and And blocks
    function updateBlocksFromText() {
        if (updatingFromBlocks || isUserTyping) return;
        
        updatingFromText = true;
        console.log("Updating blocks from text...");
        const xtextEditor = document.getElementById('xtext-editor');
        if (xtextEditor && ace) {
            const editor = ace.edit(xtextEditor);
            const text = editor.getValue();
            
            // Save cursor position
            lastCursorPosition = editor.getCursorPosition();
            
            if (text.trim() === lastTextContent.trim()) {
                updatingFromText = false;
                return;
            }
            
            try {
                // Only attempt to parse if text is not empty and contains keywords
                if (text.trim() && containsDslKeywords(text)) {
                    const ast = parseMyDsl(text);
                    const newBlockContent = JSON.stringify(ast);
                    
                    // Only update blocks if we got a valid AST with content
                    if (ast && ast.content && ast.content.length > 0 && newBlockContent !== lastBlockContent) {
                        buildBlocksFromAst(ast, workspace);
                        lastBlockContent = newBlockContent;
                    }
                }
                
                // Always update lastTextContent to prevent text from being overwritten
                lastTextContent = text;
                userEditedText = text.trim().length > 0;
            } catch (error) {
                console.warn("Error parsing text:", error);
                // Don't update lastTextContent on error to keep user's text
            }
        }
        updatingFromText = false;
    }
    
    // Check if text contains DSL keywords before attempting to parse
    function containsDslKeywords(text) {
        const keywords = ['model', 'entity', 'actions:', 'states:', 'properties:', 'Scenario:', 'Given', 'When', 'Then'];
        return keywords.some(keyword => text.includes(keyword));
    }

    // Enhanced DSL parsing with improved handling of comma-separated lists and And blocks
    function parseMyDsl(text) {
        const lines = text.split('\n').map(line => line.trim()).filter(line => line);
        const ast = { type: 'root', content: [] };
        let currentEntity = null;
        let currentScenario = null;
        let currentSection = null;

        lines.forEach(line => {
            if (line.startsWith('model')) {
                const name = line.split(' ')[1] || 'unnamed';
                ast.content.push({ type: 'model', name });
            } else if (line.startsWith('entity')) {
                const match = line.match(/entity\s+(\w+)/);
                if (match) {
                    currentEntity = { type: 'entity', name: match[1], actions: [], states: [], properties: [] };
                    ast.content.push(currentEntity);
                }
            } else if (currentEntity && line.includes('actions:')) {
                try {
                    // Improved parsing for comma-separated actions list
                    const actionsPart = line.split('actions:')[1].trim();
                    if (actionsPart) {
                        currentEntity.actions = actionsPart.split(',')
                            .map(a => a.trim())
                            .filter(a => a.length > 0);
                    }
                } catch (e) {
                    console.warn("Error parsing actions:", e);
                }
            } else if (currentEntity && line.includes('states:')) {
                try {
                    // Improved parsing for comma-separated states list
                    const statesPart = line.split('states:')[1].trim();
                    if (statesPart) {
                        currentEntity.states = statesPart.split(',')
                            .map(s => s.trim())
                            .filter(s => s.length > 0);
                    }
                } catch (e) {
                    console.warn("Error parsing states:", e);
                }
            } else if (currentEntity && line.includes('properties:')) {
                try {
                    // Improved parsing for comma-separated properties list
                    const propertiesPart = line.split('properties:')[1].trim();
                    if (propertiesPart) {
                        currentEntity.properties = propertiesPart.split(',')
                            .map(p => p.trim())
                            .filter(p => p.length > 0);
                    }
                } catch (e) {
                    console.warn("Error parsing properties:", e);
                }
            } else if (currentEntity && line === '}') {
                currentEntity = null;
            } else if (line.startsWith('Scenario:')) {
                const match = line.match(/Scenario:\s+"([^"]+)"/);
                if (match) {
                    currentScenario = { type: 'scenario', title: match[1], given: [], when: [], then: [] };
                    ast.content.push(currentScenario);
                    currentSection = null;
                }
            } else if (currentScenario) {
                if (line.startsWith('Given')) {
                    currentSection = 'given';
                    const sentence = line.substring(6).trim();
                    if (sentence) parseAndPush(sentence, currentScenario.given, false);
                } else if (line.startsWith('When')) {
                    currentSection = 'when';
                    const sentence = line.substring(5).trim();
                    if (sentence) parseAndPush(sentence, currentScenario.when, false);
                } else if (line.startsWith('Then')) {
                    currentSection = 'then';
                    const sentence = line.substring(5).trim();
                    if (sentence) parseAndPush(sentence, currentScenario.then, false);
                } else if (line.startsWith('And')) {
                    const sentence = line.substring(4).trim();
                    if (sentence && currentSection) {
                        // Flag this sentence as an "And" sentence
                        parseAndPush(sentence,
                            currentSection === 'given' ? currentScenario.given :
                            currentSection === 'when' ? currentScenario.when :
                            currentSection === 'then' ? currentScenario.then : [],
                            true);
                    }
                }
            }
        });

        function parseAndPush(sentence, target, isAnd) {
            try {
                const parsed = parseSentence(sentence);
                if (parsed) {
                    if (isAnd) {
                        // Mark this sentence as an "And" sentence
                        parsed.isAnd = true;
                    }
                    target.push(parsed);
                }
            } catch (e) {
                console.warn("Error parsing sentence:", sentence, e);
                // We don't add invalid sentences to the AST
            }
        }

        return ast;
    }

    // Enhanced sentence parser - FIXED to properly handle property state steps
    function parseSentence(sentence) {
        // Guard against empty sentences
        if (!sentence || sentence.trim() === '') {
            return null;
        }
        
        const cleanSentence = sentence.replace(/^And\s+/, '').trim();
        let match;

        try {
            // Property state step with "property" keyword (enhanced for better matching)
            if (match = cleanSentence.match(/the property (\w+) of the (\w+) "([^"]+)" is (equal to|greater than|less than)?\s*"?([^"]*)"?/)) {
                return { 
                    type: 'property_state_step', 
                    property: match[1], 
                    entity: match[2], 
                    name: match[3], 
                    comp: match[4] || '', 
                    value: match[5] 
                };
            }
            
            // State step
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" is (\w+)/)) {
                return { type: 'state_step', entity: match[1], name: match[2], state: match[3] };
            }
            // Action with object and speed to target
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+) the (\w+) "([^"]+)" to the (\w+) "([^"]+)" with "([^"]+)" speed/)) {
                return { type: 'action_complex_with_speed', entity1: match[1], name1: match[2], action: match[3], entity2: match[4], name2: match[5], entity3: match[6], name3: match[7], speed: match[8] };
            }
            // Action with object to target
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+) the (\w+) "([^"]+)" to the (\w+) "([^"]+)"/)) {
                return { type: 'action_complex', entity1: match[1], name1: match[2], action: match[3], entity2: match[4], name2: match[5], entity3: match[6], name3: match[7] };
            }
            // Action with object
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+) the (\w+) "([^"]+)"/)) {
                return { type: 'action_with_object', entity1: match[1], name1: match[2], action: match[3], entity2: match[4], name2: match[5] };
            }
            // Action to position with speed
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+) to position "([^"]+)" with "([^"]+)" speed/)) {
                return { type: 'action_to_position_with_speed', entity: match[1], name: match[2], action: match[3], position: match[4], speed: match[5] };
            }
            // Action to position
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+) to position "([^"]+)"/)) {
                return { type: 'action_to_position', entity: match[1], name: match[2], action: match[3], position: match[4] };
            }
            // Action with speed
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+) with "([^"]+)" speed/)) {
                return { type: 'action_with_speed', entity: match[1], name: match[2], action: match[3], speed: match[4] };
            }
            // Simple action
            if (match = cleanSentence.match(/the (\w+) "([^"]+)" (\w+)$/)) {
                return { type: 'action_simple', entity: match[1], name: match[2], action: match[3] };
            }

            console.warn("Failed to parse sentence:", cleanSentence);
            return null;
        } catch (error) {
            console.warn("Error in sentence parsing:", error);
            return null;
        }
    }

    // Detect when user is typing
    function startTypingTimer() {
        isUserTyping = true;
        clearTimeout(typingTimer);
        typingTimer = setTimeout(() => {
            isUserTyping = false;
            // Try to update blocks once typing has paused
            updateBlocksFromTextDebounced();
        }, 1000); // Longer timeout for typing detection
    }

    // Build blocks from AST with improved handling of And blocks
    function buildBlocksFromAst(ast, workspace) {
        workspace.clear();
        let previousBlock = null;

        ast.content.forEach(item => {
            let newBlock;
            if (item.type === 'model') {
                newBlock = workspace.newBlock('model');
                newBlock.setFieldValue(item.name, 'NAME');
            } else if (item.type === 'entity') {
                newBlock = buildEntityBlock(item, workspace);
            } else if (item.type === 'scenario') {
                newBlock = buildScenarioBlock(item, workspace);
            }
            if (newBlock) {
                newBlock.initSvg();
                newBlock.render();
                if (previousBlock && previousBlock.nextConnection && newBlock.previousConnection) {
                    previousBlock.nextConnection.connect(newBlock.previousConnection);
                }
                if (!previousBlock) {
                    newBlock.moveBy(50, 50);
                }
                previousBlock = newBlock;
            }
        });

        console.log("Blocks rebuilt from AST and connected");
        Blockly.svgResize(workspace);
    }

    // Build entity block
    function buildEntityBlock(entity, workspace) {
        const entityBlock = workspace.newBlock('entity');
        entityBlock.setFieldValue(entity.name, 'NAME');
        entityBlock.initSvg();
        entityBlock.render();

        let actionPrev = null;
        entity.actions.forEach(actionName => {
            const actionBlock = workspace.newBlock('action');
            actionBlock.setFieldValue(actionName, 'NAME');
            actionBlock.initSvg();
            actionBlock.render();
            if (actionPrev) {
                actionBlock.previousConnection.connect(actionPrev.nextConnection);
            } else {
                entityBlock.getInput('ACTIONS').connection.connect(actionBlock.previousConnection);
            }
            actionPrev = actionBlock;
        });

        let statePrev = null;
        entity.states.forEach(stateName => {
            const stateBlock = workspace.newBlock('state');
            stateBlock.setFieldValue(stateName, 'NAME');
            stateBlock.initSvg();
            stateBlock.render();
            if (statePrev) {
                stateBlock.previousConnection.connect(statePrev.nextConnection);
            } else {
                entityBlock.getInput('STATES').connection.connect(stateBlock.previousConnection);
            }
            statePrev = stateBlock;
        });

        let propPrev = null;
        entity.properties.forEach(propName => {
            const propBlock = workspace.newBlock('property');
            propBlock.setFieldValue(propName, 'NAME');
            propBlock.initSvg();
            propBlock.render();
            if (propPrev) {
                propBlock.previousConnection.connect(propPrev.nextConnection);
            } else {
                entityBlock.getInput('PROPERTIES').connection.connect(propBlock.previousConnection);
            }
            propPrev = propBlock;
        });

        return entityBlock;
    }

    // Build scenario block with proper And block handling
    function buildScenarioBlock(scenario, workspace) {
        const scenarioBlock = workspace.newBlock('scenario');
        scenarioBlock.setFieldValue(scenario.title, 'TITLE');
        scenarioBlock.initSvg();
        scenarioBlock.render();

        // Build the Given section with And blocks
        if (scenario.given.length > 0) {
            let prevBlock = null;
            
            scenario.given.forEach((sentence, index) => {
                let sentenceBlock = buildSentenceBlock(sentence, 'given', workspace);
                if (!sentenceBlock) return;
                
                // For And sentences, wrap in an And block
                if (index > 0 && sentence.isAnd) {
                    const andBlock = workspace.newBlock('and_given');
                    andBlock.initSvg();
                    andBlock.render();
                    andBlock.getInput('SENTENCE').connection.connect(sentenceBlock.previousConnection);
                    
                    if (prevBlock) {
                        // Connect the And block to the previous block
                        andBlock.previousConnection.connect(prevBlock.nextConnection);
                    }
                    prevBlock = andBlock;
                } else {
                    // First sentence connects directly to the scenario
                    if (index === 0) {
                        scenarioBlock.getInput('GIVEN').connection.connect(sentenceBlock.previousConnection);
                    } else if (prevBlock && prevBlock.nextConnection) {
                        sentenceBlock.previousConnection.connect(prevBlock.nextConnection);
                    }
                    prevBlock = sentenceBlock;
                }
            });
        }
        
        // Build the When section with And blocks
        if (scenario.when.length > 0) {
            let prevBlock = null;
            
            scenario.when.forEach((sentence, index) => {
                let sentenceBlock = buildSentenceBlock(sentence, 'when', workspace);
                if (!sentenceBlock) return;
                
                // For And sentences, wrap in an And block
                if (index > 0 && sentence.isAnd) {
                    const andBlock = workspace.newBlock('and_when');
                    andBlock.initSvg();
                    andBlock.render();
                    andBlock.getInput('SENTENCE').connection.connect(sentenceBlock.previousConnection);
                    
                    if (prevBlock) {
                        // Connect the And block to the previous block
                        andBlock.previousConnection.connect(prevBlock.nextConnection);
                    }
                    prevBlock = andBlock;
                } else {
                    // First sentence connects directly to the scenario
                    if (index === 0) {
                        scenarioBlock.getInput('WHEN').connection.connect(sentenceBlock.previousConnection);
                    } else if (prevBlock && prevBlock.nextConnection) {
                        sentenceBlock.previousConnection.connect(prevBlock.nextConnection);
                    }
                    prevBlock = sentenceBlock;
                }
            });
        }
        
        // Build the Then section with And blocks
        if (scenario.then.length > 0) {
            let prevBlock = null;
            
            scenario.then.forEach((sentence, index) => {
                let sentenceBlock = buildSentenceBlock(sentence, 'then', workspace);
                if (!sentenceBlock) return;
                
                // For And sentences, wrap in an And block
                if (index > 0 && sentence.isAnd) {
                    const andBlock = workspace.newBlock('and_then');
                    andBlock.initSvg();
                    andBlock.render();
                    andBlock.getInput('SENTENCE').connection.connect(sentenceBlock.previousConnection);
                    
                    if (prevBlock) {
                        // Connect the And block to the previous block
                        andBlock.previousConnection.connect(prevBlock.nextConnection);
                    }
                    prevBlock = andBlock;
                } else {
                    // First sentence connects directly to the scenario
                    if (index === 0) {
                        scenarioBlock.getInput('THEN').connection.connect(sentenceBlock.previousConnection);
                    } else if (prevBlock && prevBlock.nextConnection) {
                        sentenceBlock.previousConnection.connect(prevBlock.nextConnection);
                    }
                    prevBlock = sentenceBlock;
                }
            });
        }

        return scenarioBlock;
    }

    // Build sentence block with proper section detection
    function buildSentenceBlock(sentence, section, workspace) {
        let block;
        
        // Determine which block type to create based on sentence type and section
        if (sentence.type === 'state_step') {
            block = workspace.newBlock(section === 'then' ? 'state_step_then' : 'state_step');
            block.setFieldValue(sentence.entity, 'ENTITY');
            block.setFieldValue(sentence.name, 'NAME');
            block.setFieldValue(sentence.state, 'STATE');
        } else if (sentence.type === 'property_state_step') {
            block = workspace.newBlock(section === 'then' ? 'property_state_step_then' : 'property_state_step');
            block.setFieldValue(sentence.property, 'PROPERTY');
            block.setFieldValue(sentence.entity, 'ENTITY');
            block.setFieldValue(sentence.name, 'NAME');
            block.setFieldValue(sentence.comp || '', 'COMP');
            block.setFieldValue(sentence.value, 'VALUE');
        } else if (sentence.type === 'action_simple') {
            block = workspace.newBlock('action_simple');
            block.setFieldValue(sentence.entity, 'ENTITY');
            block.setFieldValue(sentence.name, 'NAME');
            block.setFieldValue(sentence.action, 'ACTION');
        } else if (sentence.type === 'action_with_object') {
            block = workspace.newBlock('action_with_object');
            block.setFieldValue(sentence.entity1, 'ENTITY1');
            block.setFieldValue(sentence.name1, 'NAME1');
            block.setFieldValue(sentence.action, 'ACTION');
            block.setFieldValue(sentence.entity2, 'ENTITY2');
            block.setFieldValue(sentence.name2, 'NAME2');
        } else if (sentence.type === 'action_complex') {
            block = workspace.newBlock('action_complex');
            block.setFieldValue(sentence.entity1, 'ENTITY1');
            block.setFieldValue(sentence.name1, 'NAME1');
            block.setFieldValue(sentence.action, 'ACTION');
            block.setFieldValue(sentence.entity2, 'ENTITY2');
            block.setFieldValue(sentence.name2, 'NAME2');
            block.setFieldValue(sentence.entity3, 'ENTITY3');
            block.setFieldValue(sentence.name3, 'NAME3');
        } else if (sentence.type === 'action_complex_with_speed') {
            block = workspace.newBlock('action_complex_with_speed');
            block.setFieldValue(sentence.entity1, 'ENTITY1');
            block.setFieldValue(sentence.name1, 'NAME1');
            block.setFieldValue(sentence.action, 'ACTION');
            block.setFieldValue(sentence.entity2, 'ENTITY2');
            block.setFieldValue(sentence.name2, 'NAME2');
            block.setFieldValue(sentence.entity3, 'ENTITY3');
            block.setFieldValue(sentence.name3, 'NAME3');
            block.setFieldValue(sentence.speed, 'SPEED');
        } else if (sentence.type === 'action_with_speed') {
            block = workspace.newBlock('action_with_speed');
            block.setFieldValue(sentence.entity, 'ENTITY');
            block.setFieldValue(sentence.name, 'NAME');
            block.setFieldValue(sentence.action, 'ACTION');
            block.setFieldValue(sentence.speed, 'SPEED');
        } else if (sentence.type === 'action_to_position') {
            block = workspace.newBlock('action_to_position');
            block.setFieldValue(sentence.entity, 'ENTITY');
            block.setFieldValue(sentence.name, 'NAME');
            block.setFieldValue(sentence.action, 'ACTION');
            block.setFieldValue(sentence.position, 'POSITION');
        } else if (sentence.type === 'action_to_position_with_speed') {
            block = workspace.newBlock('action_to_position_with_speed');
            block.setFieldValue(sentence.entity, 'ENTITY');
            block.setFieldValue(sentence.name, 'NAME');
            block.setFieldValue(sentence.action, 'ACTION');
            block.setFieldValue(sentence.position, 'POSITION');
            block.setFieldValue(sentence.speed, 'SPEED');
        } else {
            console.warn(`Unsupported sentence type "${sentence.type}" for section "${section}"`);
            return null;
        }

        if (block) {
            block.initSvg();
            block.render();
        }
        return block;
    }

    // Debounced update functions
    const updateTextFromBlocksDebounced = debounce(updateTextFromBlocks, 300);
    const updateBlocksFromTextDebounced = debounce(updateBlocksFromText, 800); // Longer debounce when parsing text

    // Setup synchronization
    const xtextEditor = document.getElementById('xtext-editor');
    if (xtextEditor && ace) {
        const editor = ace.edit(xtextEditor);
        editor.setValue('', -1);
        editor.setReadOnly(false);

        workspace.addChangeListener(event => {
            if (event.type === Blockly.Events.UI) return;
            console.log("Blockly change detected:", event.type);
            updateTextFromBlocksDebounced();
        });

        editor.session.on('change', () => {
            console.log("Text editor change detected");
            startTypingTimer(); // Flag that user is actively typing
            userEditedText = true; // Mark that user has edited text
        });

        workspace.clear();
        lastTextContent = '';
        lastBlockContent = '';
    } else {
        console.error("Ace editor or xtext-editor div not found.");
        workspace.clear();
    }
}






/*-----------------------------------------------------------------------------*/
function createToolbox() {
    const toolboxXml = `
        <xml id="toolbox" style="display: none">
            <category name="Model" colour="230">
                <block type="model"></block>
            </category>
            <category name="Entities" colour="160">
                <block type="entity"></block>
                <block type="action"></block>
                <block type="state"></block>
                <block type="property"></block>
            </category>
            <category name="Scenarios" colour="300">
                <block type="scenario"></block>
                <category name="Given" colour="290">
                    <block type="state_step"></block>
                    <block type="property_state_step"></block>
                    <block type="and_given"></block>
                </category>
                <category name="When" colour="50">
                    <block type="action_simple"></block>
                    <block type="action_with_object"></block>
                    <block type="action_complex"></block>
                    <block type="action_complex_with_speed"></block>
                    <block type="action_with_speed"></block>
                    <block type="action_to_position"></block>
                    <block type="action_to_position_with_speed"></block>
                    <block type="and_when"></block>
                </category>
                <category name="Then" colour="30">
                    <block type="state_step_then"></block>
                    <block type="property_state_step_then"></block>
                    <block type="and_then"></block>
                </category>
            </category>
        </xml>
    `;
    return toolboxXml.trim();
}

if (typeof require === 'undefined') {
    document.addEventListener('DOMContentLoaded', initializeBlockly);
}