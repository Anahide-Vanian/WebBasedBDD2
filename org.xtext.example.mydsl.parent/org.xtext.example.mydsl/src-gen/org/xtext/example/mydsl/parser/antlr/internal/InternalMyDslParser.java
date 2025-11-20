package org.xtext.example.mydsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.xtext.example.mydsl.services.MyDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalMyDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'model'", "'entity'", "'{'", "'actions:'", "','", "'states:'", "'properties:'", "'}'", "'equal'", "'to'", "'greater'", "'than'", "'less'", "'Scenario:'", "'Given'", "'And'", "'When'", "'Then'", "'the'", "'is'", "'property'", "'of'", "'with'"
    };
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalMyDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalMyDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalMyDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalMyDsl.g"; }



     	private MyDslGrammarAccess grammarAccess;

        public InternalMyDslParser(TokenStream input, MyDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected MyDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalMyDsl.g:64:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;


        try {
            // InternalMyDsl.g:64:46: (iv_ruleModel= ruleModel EOF )
            // InternalMyDsl.g:65:2: iv_ruleModel= ruleModel EOF
            {
             newCompositeNode(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModel=ruleModel();

            state._fsp--;

             current =iv_ruleModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalMyDsl.g:71:1: ruleModel returns [EObject current=null] : ( (otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) ) ) ( ( (lv_entities_2_0= ruleEntityDef ) ) | ( (lv_scenarios_3_0= ruleScenario ) ) )* ) ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_entities_2_0 = null;

        EObject lv_scenarios_3_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:77:2: ( ( (otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) ) ) ( ( (lv_entities_2_0= ruleEntityDef ) ) | ( (lv_scenarios_3_0= ruleScenario ) ) )* ) )
            // InternalMyDsl.g:78:2: ( (otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) ) ) ( ( (lv_entities_2_0= ruleEntityDef ) ) | ( (lv_scenarios_3_0= ruleScenario ) ) )* )
            {
            // InternalMyDsl.g:78:2: ( (otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) ) ) ( ( (lv_entities_2_0= ruleEntityDef ) ) | ( (lv_scenarios_3_0= ruleScenario ) ) )* )
            // InternalMyDsl.g:79:3: (otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) ) ) ( ( (lv_entities_2_0= ruleEntityDef ) ) | ( (lv_scenarios_3_0= ruleScenario ) ) )*
            {
            // InternalMyDsl.g:79:3: (otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) ) )
            // InternalMyDsl.g:80:4: otherlv_0= 'model' ( (lv_name_1_0= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            				newLeafNode(otherlv_0, grammarAccess.getModelAccess().getModelKeyword_0_0());
            			
            // InternalMyDsl.g:84:4: ( (lv_name_1_0= RULE_ID ) )
            // InternalMyDsl.g:85:5: (lv_name_1_0= RULE_ID )
            {
            // InternalMyDsl.g:85:5: (lv_name_1_0= RULE_ID )
            // InternalMyDsl.g:86:6: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            						newLeafNode(lv_name_1_0, grammarAccess.getModelAccess().getNameIDTerminalRuleCall_0_1_0());
            					

            						if (current==null) {
            							current = createModelElement(grammarAccess.getModelRule());
            						}
            						setWithLastConsumed(
            							current,
            							"name",
            							lv_name_1_0,
            							"org.eclipse.xtext.common.Terminals.ID");
            					

            }


            }


            }

            // InternalMyDsl.g:103:3: ( ( (lv_entities_2_0= ruleEntityDef ) ) | ( (lv_scenarios_3_0= ruleScenario ) ) )*
            loop1:
            do {
                int alt1=3;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==12) ) {
                    alt1=1;
                }
                else if ( (LA1_0==24) ) {
                    alt1=2;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalMyDsl.g:104:4: ( (lv_entities_2_0= ruleEntityDef ) )
            	    {
            	    // InternalMyDsl.g:104:4: ( (lv_entities_2_0= ruleEntityDef ) )
            	    // InternalMyDsl.g:105:5: (lv_entities_2_0= ruleEntityDef )
            	    {
            	    // InternalMyDsl.g:105:5: (lv_entities_2_0= ruleEntityDef )
            	    // InternalMyDsl.g:106:6: lv_entities_2_0= ruleEntityDef
            	    {

            	    						newCompositeNode(grammarAccess.getModelAccess().getEntitiesEntityDefParserRuleCall_1_0_0());
            	    					
            	    pushFollow(FOLLOW_4);
            	    lv_entities_2_0=ruleEntityDef();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getModelRule());
            	    						}
            	    						add(
            	    							current,
            	    							"entities",
            	    							lv_entities_2_0,
            	    							"org.xtext.example.mydsl.MyDsl.EntityDef");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalMyDsl.g:124:4: ( (lv_scenarios_3_0= ruleScenario ) )
            	    {
            	    // InternalMyDsl.g:124:4: ( (lv_scenarios_3_0= ruleScenario ) )
            	    // InternalMyDsl.g:125:5: (lv_scenarios_3_0= ruleScenario )
            	    {
            	    // InternalMyDsl.g:125:5: (lv_scenarios_3_0= ruleScenario )
            	    // InternalMyDsl.g:126:6: lv_scenarios_3_0= ruleScenario
            	    {

            	    						newCompositeNode(grammarAccess.getModelAccess().getScenariosScenarioParserRuleCall_1_1_0());
            	    					
            	    pushFollow(FOLLOW_4);
            	    lv_scenarios_3_0=ruleScenario();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getModelRule());
            	    						}
            	    						add(
            	    							current,
            	    							"scenarios",
            	    							lv_scenarios_3_0,
            	    							"org.xtext.example.mydsl.MyDsl.Scenario");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleEntityDef"
    // InternalMyDsl.g:148:1: entryRuleEntityDef returns [EObject current=null] : iv_ruleEntityDef= ruleEntityDef EOF ;
    public final EObject entryRuleEntityDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEntityDef = null;


        try {
            // InternalMyDsl.g:148:50: (iv_ruleEntityDef= ruleEntityDef EOF )
            // InternalMyDsl.g:149:2: iv_ruleEntityDef= ruleEntityDef EOF
            {
             newCompositeNode(grammarAccess.getEntityDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEntityDef=ruleEntityDef();

            state._fsp--;

             current =iv_ruleEntityDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEntityDef"


    // $ANTLR start "ruleEntityDef"
    // InternalMyDsl.g:155:1: ruleEntityDef returns [EObject current=null] : (otherlv_0= 'entity' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )* )? (otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )* )? (otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )* )? otherlv_15= '}' ) ;
    public final EObject ruleEntityDef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        EObject lv_actions_4_0 = null;

        EObject lv_actions_6_0 = null;

        EObject lv_states_8_0 = null;

        EObject lv_states_10_0 = null;

        EObject lv_properties_12_0 = null;

        EObject lv_properties_14_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:161:2: ( (otherlv_0= 'entity' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )* )? (otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )* )? (otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )* )? otherlv_15= '}' ) )
            // InternalMyDsl.g:162:2: (otherlv_0= 'entity' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )* )? (otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )* )? (otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )* )? otherlv_15= '}' )
            {
            // InternalMyDsl.g:162:2: (otherlv_0= 'entity' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )* )? (otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )* )? (otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )* )? otherlv_15= '}' )
            // InternalMyDsl.g:163:3: otherlv_0= 'entity' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )* )? (otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )* )? (otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )* )? otherlv_15= '}'
            {
            otherlv_0=(Token)match(input,12,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getEntityDefAccess().getEntityKeyword_0());
            		
            // InternalMyDsl.g:167:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMyDsl.g:168:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMyDsl.g:168:4: (lv_name_1_0= RULE_ID )
            // InternalMyDsl.g:169:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getEntityDefAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEntityDefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getEntityDefAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalMyDsl.g:189:3: (otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )* )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==14) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalMyDsl.g:190:4: otherlv_3= 'actions:' ( (lv_actions_4_0= ruleActionDef ) ) (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )*
                    {
                    otherlv_3=(Token)match(input,14,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getEntityDefAccess().getActionsKeyword_3_0());
                    			
                    // InternalMyDsl.g:194:4: ( (lv_actions_4_0= ruleActionDef ) )
                    // InternalMyDsl.g:195:5: (lv_actions_4_0= ruleActionDef )
                    {
                    // InternalMyDsl.g:195:5: (lv_actions_4_0= ruleActionDef )
                    // InternalMyDsl.g:196:6: lv_actions_4_0= ruleActionDef
                    {

                    						newCompositeNode(grammarAccess.getEntityDefAccess().getActionsActionDefParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_7);
                    lv_actions_4_0=ruleActionDef();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEntityDefRule());
                    						}
                    						add(
                    							current,
                    							"actions",
                    							lv_actions_4_0,
                    							"org.xtext.example.mydsl.MyDsl.ActionDef");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalMyDsl.g:213:4: (otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) ) )*
                    loop2:
                    do {
                        int alt2=2;
                        int LA2_0 = input.LA(1);

                        if ( (LA2_0==15) ) {
                            alt2=1;
                        }


                        switch (alt2) {
                    	case 1 :
                    	    // InternalMyDsl.g:214:5: otherlv_5= ',' ( (lv_actions_6_0= ruleActionDef ) )
                    	    {
                    	    otherlv_5=(Token)match(input,15,FOLLOW_3); 

                    	    					newLeafNode(otherlv_5, grammarAccess.getEntityDefAccess().getCommaKeyword_3_2_0());
                    	    				
                    	    // InternalMyDsl.g:218:5: ( (lv_actions_6_0= ruleActionDef ) )
                    	    // InternalMyDsl.g:219:6: (lv_actions_6_0= ruleActionDef )
                    	    {
                    	    // InternalMyDsl.g:219:6: (lv_actions_6_0= ruleActionDef )
                    	    // InternalMyDsl.g:220:7: lv_actions_6_0= ruleActionDef
                    	    {

                    	    							newCompositeNode(grammarAccess.getEntityDefAccess().getActionsActionDefParserRuleCall_3_2_1_0());
                    	    						
                    	    pushFollow(FOLLOW_7);
                    	    lv_actions_6_0=ruleActionDef();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getEntityDefRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"actions",
                    	    								lv_actions_6_0,
                    	    								"org.xtext.example.mydsl.MyDsl.ActionDef");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop2;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalMyDsl.g:239:3: (otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )* )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==16) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalMyDsl.g:240:4: otherlv_7= 'states:' ( (lv_states_8_0= ruleStateDef ) ) (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )*
                    {
                    otherlv_7=(Token)match(input,16,FOLLOW_3); 

                    				newLeafNode(otherlv_7, grammarAccess.getEntityDefAccess().getStatesKeyword_4_0());
                    			
                    // InternalMyDsl.g:244:4: ( (lv_states_8_0= ruleStateDef ) )
                    // InternalMyDsl.g:245:5: (lv_states_8_0= ruleStateDef )
                    {
                    // InternalMyDsl.g:245:5: (lv_states_8_0= ruleStateDef )
                    // InternalMyDsl.g:246:6: lv_states_8_0= ruleStateDef
                    {

                    						newCompositeNode(grammarAccess.getEntityDefAccess().getStatesStateDefParserRuleCall_4_1_0());
                    					
                    pushFollow(FOLLOW_8);
                    lv_states_8_0=ruleStateDef();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEntityDefRule());
                    						}
                    						add(
                    							current,
                    							"states",
                    							lv_states_8_0,
                    							"org.xtext.example.mydsl.MyDsl.StateDef");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalMyDsl.g:263:4: (otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) ) )*
                    loop4:
                    do {
                        int alt4=2;
                        int LA4_0 = input.LA(1);

                        if ( (LA4_0==15) ) {
                            alt4=1;
                        }


                        switch (alt4) {
                    	case 1 :
                    	    // InternalMyDsl.g:264:5: otherlv_9= ',' ( (lv_states_10_0= ruleStateDef ) )
                    	    {
                    	    otherlv_9=(Token)match(input,15,FOLLOW_3); 

                    	    					newLeafNode(otherlv_9, grammarAccess.getEntityDefAccess().getCommaKeyword_4_2_0());
                    	    				
                    	    // InternalMyDsl.g:268:5: ( (lv_states_10_0= ruleStateDef ) )
                    	    // InternalMyDsl.g:269:6: (lv_states_10_0= ruleStateDef )
                    	    {
                    	    // InternalMyDsl.g:269:6: (lv_states_10_0= ruleStateDef )
                    	    // InternalMyDsl.g:270:7: lv_states_10_0= ruleStateDef
                    	    {

                    	    							newCompositeNode(grammarAccess.getEntityDefAccess().getStatesStateDefParserRuleCall_4_2_1_0());
                    	    						
                    	    pushFollow(FOLLOW_8);
                    	    lv_states_10_0=ruleStateDef();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getEntityDefRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"states",
                    	    								lv_states_10_0,
                    	    								"org.xtext.example.mydsl.MyDsl.StateDef");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop4;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalMyDsl.g:289:3: (otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )* )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==17) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalMyDsl.g:290:4: otherlv_11= 'properties:' ( (lv_properties_12_0= rulePropertyDef ) ) (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )*
                    {
                    otherlv_11=(Token)match(input,17,FOLLOW_3); 

                    				newLeafNode(otherlv_11, grammarAccess.getEntityDefAccess().getPropertiesKeyword_5_0());
                    			
                    // InternalMyDsl.g:294:4: ( (lv_properties_12_0= rulePropertyDef ) )
                    // InternalMyDsl.g:295:5: (lv_properties_12_0= rulePropertyDef )
                    {
                    // InternalMyDsl.g:295:5: (lv_properties_12_0= rulePropertyDef )
                    // InternalMyDsl.g:296:6: lv_properties_12_0= rulePropertyDef
                    {

                    						newCompositeNode(grammarAccess.getEntityDefAccess().getPropertiesPropertyDefParserRuleCall_5_1_0());
                    					
                    pushFollow(FOLLOW_9);
                    lv_properties_12_0=rulePropertyDef();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEntityDefRule());
                    						}
                    						add(
                    							current,
                    							"properties",
                    							lv_properties_12_0,
                    							"org.xtext.example.mydsl.MyDsl.PropertyDef");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalMyDsl.g:313:4: (otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) ) )*
                    loop6:
                    do {
                        int alt6=2;
                        int LA6_0 = input.LA(1);

                        if ( (LA6_0==15) ) {
                            alt6=1;
                        }


                        switch (alt6) {
                    	case 1 :
                    	    // InternalMyDsl.g:314:5: otherlv_13= ',' ( (lv_properties_14_0= rulePropertyDef ) )
                    	    {
                    	    otherlv_13=(Token)match(input,15,FOLLOW_3); 

                    	    					newLeafNode(otherlv_13, grammarAccess.getEntityDefAccess().getCommaKeyword_5_2_0());
                    	    				
                    	    // InternalMyDsl.g:318:5: ( (lv_properties_14_0= rulePropertyDef ) )
                    	    // InternalMyDsl.g:319:6: (lv_properties_14_0= rulePropertyDef )
                    	    {
                    	    // InternalMyDsl.g:319:6: (lv_properties_14_0= rulePropertyDef )
                    	    // InternalMyDsl.g:320:7: lv_properties_14_0= rulePropertyDef
                    	    {

                    	    							newCompositeNode(grammarAccess.getEntityDefAccess().getPropertiesPropertyDefParserRuleCall_5_2_1_0());
                    	    						
                    	    pushFollow(FOLLOW_9);
                    	    lv_properties_14_0=rulePropertyDef();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getEntityDefRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"properties",
                    	    								lv_properties_14_0,
                    	    								"org.xtext.example.mydsl.MyDsl.PropertyDef");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop6;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_15=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_15, grammarAccess.getEntityDefAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEntityDef"


    // $ANTLR start "entryRuleActionDef"
    // InternalMyDsl.g:347:1: entryRuleActionDef returns [EObject current=null] : iv_ruleActionDef= ruleActionDef EOF ;
    public final EObject entryRuleActionDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleActionDef = null;


        try {
            // InternalMyDsl.g:347:50: (iv_ruleActionDef= ruleActionDef EOF )
            // InternalMyDsl.g:348:2: iv_ruleActionDef= ruleActionDef EOF
            {
             newCompositeNode(grammarAccess.getActionDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleActionDef=ruleActionDef();

            state._fsp--;

             current =iv_ruleActionDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleActionDef"


    // $ANTLR start "ruleActionDef"
    // InternalMyDsl.g:354:1: ruleActionDef returns [EObject current=null] : ( (lv_name_0_0= RULE_ID ) ) ;
    public final EObject ruleActionDef() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:360:2: ( ( (lv_name_0_0= RULE_ID ) ) )
            // InternalMyDsl.g:361:2: ( (lv_name_0_0= RULE_ID ) )
            {
            // InternalMyDsl.g:361:2: ( (lv_name_0_0= RULE_ID ) )
            // InternalMyDsl.g:362:3: (lv_name_0_0= RULE_ID )
            {
            // InternalMyDsl.g:362:3: (lv_name_0_0= RULE_ID )
            // InternalMyDsl.g:363:4: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            				newLeafNode(lv_name_0_0, grammarAccess.getActionDefAccess().getNameIDTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getActionDefRule());
            				}
            				setWithLastConsumed(
            					current,
            					"name",
            					lv_name_0_0,
            					"org.eclipse.xtext.common.Terminals.ID");
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActionDef"


    // $ANTLR start "entryRulePropertyDef"
    // InternalMyDsl.g:382:1: entryRulePropertyDef returns [EObject current=null] : iv_rulePropertyDef= rulePropertyDef EOF ;
    public final EObject entryRulePropertyDef() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePropertyDef = null;


        try {
            // InternalMyDsl.g:382:52: (iv_rulePropertyDef= rulePropertyDef EOF )
            // InternalMyDsl.g:383:2: iv_rulePropertyDef= rulePropertyDef EOF
            {
             newCompositeNode(grammarAccess.getPropertyDefRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePropertyDef=rulePropertyDef();

            state._fsp--;

             current =iv_rulePropertyDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePropertyDef"


    // $ANTLR start "rulePropertyDef"
    // InternalMyDsl.g:389:1: rulePropertyDef returns [EObject current=null] : ( (lv_name_0_0= RULE_ID ) ) ;
    public final EObject rulePropertyDef() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:395:2: ( ( (lv_name_0_0= RULE_ID ) ) )
            // InternalMyDsl.g:396:2: ( (lv_name_0_0= RULE_ID ) )
            {
            // InternalMyDsl.g:396:2: ( (lv_name_0_0= RULE_ID ) )
            // InternalMyDsl.g:397:3: (lv_name_0_0= RULE_ID )
            {
            // InternalMyDsl.g:397:3: (lv_name_0_0= RULE_ID )
            // InternalMyDsl.g:398:4: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            				newLeafNode(lv_name_0_0, grammarAccess.getPropertyDefAccess().getNameIDTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getPropertyDefRule());
            				}
            				setWithLastConsumed(
            					current,
            					"name",
            					lv_name_0_0,
            					"org.eclipse.xtext.common.Terminals.ID");
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePropertyDef"


    // $ANTLR start "entryRuleStateDef"
    // InternalMyDsl.g:417:1: entryRuleStateDef returns [EObject current=null] : iv_ruleStateDef= ruleStateDef EOF ;
    public final EObject entryRuleStateDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStateDef = null;


        try {
            // InternalMyDsl.g:417:49: (iv_ruleStateDef= ruleStateDef EOF )
            // InternalMyDsl.g:418:2: iv_ruleStateDef= ruleStateDef EOF
            {
             newCompositeNode(grammarAccess.getStateDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStateDef=ruleStateDef();

            state._fsp--;

             current =iv_ruleStateDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStateDef"


    // $ANTLR start "ruleStateDef"
    // InternalMyDsl.g:424:1: ruleStateDef returns [EObject current=null] : ( (lv_name_0_0= RULE_ID ) ) ;
    public final EObject ruleStateDef() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;


        	enterRule();

        try {
            // InternalMyDsl.g:430:2: ( ( (lv_name_0_0= RULE_ID ) ) )
            // InternalMyDsl.g:431:2: ( (lv_name_0_0= RULE_ID ) )
            {
            // InternalMyDsl.g:431:2: ( (lv_name_0_0= RULE_ID ) )
            // InternalMyDsl.g:432:3: (lv_name_0_0= RULE_ID )
            {
            // InternalMyDsl.g:432:3: (lv_name_0_0= RULE_ID )
            // InternalMyDsl.g:433:4: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            				newLeafNode(lv_name_0_0, grammarAccess.getStateDefAccess().getNameIDTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getStateDefRule());
            				}
            				setWithLastConsumed(
            					current,
            					"name",
            					lv_name_0_0,
            					"org.eclipse.xtext.common.Terminals.ID");
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStateDef"


    // $ANTLR start "entryRuleCompEnum"
    // InternalMyDsl.g:452:1: entryRuleCompEnum returns [EObject current=null] : iv_ruleCompEnum= ruleCompEnum EOF ;
    public final EObject entryRuleCompEnum() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCompEnum = null;


        try {
            // InternalMyDsl.g:452:49: (iv_ruleCompEnum= ruleCompEnum EOF )
            // InternalMyDsl.g:453:2: iv_ruleCompEnum= ruleCompEnum EOF
            {
             newCompositeNode(grammarAccess.getCompEnumRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCompEnum=ruleCompEnum();

            state._fsp--;

             current =iv_ruleCompEnum; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCompEnum"


    // $ANTLR start "ruleCompEnum"
    // InternalMyDsl.g:459:1: ruleCompEnum returns [EObject current=null] : ( ( ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to' ) | ( ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than' ) | ( ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than' ) ) ;
    public final EObject ruleCompEnum() throws RecognitionException {
        EObject current = null;

        Token lv_EQUALTO_0_0=null;
        Token otherlv_1=null;
        Token lv_GREATERTHAN_2_0=null;
        Token otherlv_3=null;
        Token lv_LESSTHAN_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalMyDsl.g:465:2: ( ( ( ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to' ) | ( ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than' ) | ( ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than' ) ) )
            // InternalMyDsl.g:466:2: ( ( ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to' ) | ( ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than' ) | ( ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than' ) )
            {
            // InternalMyDsl.g:466:2: ( ( ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to' ) | ( ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than' ) | ( ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than' ) )
            int alt8=3;
            switch ( input.LA(1) ) {
            case 19:
                {
                alt8=1;
                }
                break;
            case 21:
                {
                alt8=2;
                }
                break;
            case 23:
                {
                alt8=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalMyDsl.g:467:3: ( ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to' )
                    {
                    // InternalMyDsl.g:467:3: ( ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to' )
                    // InternalMyDsl.g:468:4: ( (lv_EQUALTO_0_0= 'equal' ) ) otherlv_1= 'to'
                    {
                    // InternalMyDsl.g:468:4: ( (lv_EQUALTO_0_0= 'equal' ) )
                    // InternalMyDsl.g:469:5: (lv_EQUALTO_0_0= 'equal' )
                    {
                    // InternalMyDsl.g:469:5: (lv_EQUALTO_0_0= 'equal' )
                    // InternalMyDsl.g:470:6: lv_EQUALTO_0_0= 'equal'
                    {
                    lv_EQUALTO_0_0=(Token)match(input,19,FOLLOW_10); 

                    						newLeafNode(lv_EQUALTO_0_0, grammarAccess.getCompEnumAccess().getEQUALTOEqualKeyword_0_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCompEnumRule());
                    						}
                    						setWithLastConsumed(current, "EQUALTO", lv_EQUALTO_0_0, "equal");
                    					

                    }


                    }

                    otherlv_1=(Token)match(input,20,FOLLOW_2); 

                    				newLeafNode(otherlv_1, grammarAccess.getCompEnumAccess().getToKeyword_0_1());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:488:3: ( ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than' )
                    {
                    // InternalMyDsl.g:488:3: ( ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than' )
                    // InternalMyDsl.g:489:4: ( (lv_GREATERTHAN_2_0= 'greater' ) ) otherlv_3= 'than'
                    {
                    // InternalMyDsl.g:489:4: ( (lv_GREATERTHAN_2_0= 'greater' ) )
                    // InternalMyDsl.g:490:5: (lv_GREATERTHAN_2_0= 'greater' )
                    {
                    // InternalMyDsl.g:490:5: (lv_GREATERTHAN_2_0= 'greater' )
                    // InternalMyDsl.g:491:6: lv_GREATERTHAN_2_0= 'greater'
                    {
                    lv_GREATERTHAN_2_0=(Token)match(input,21,FOLLOW_11); 

                    						newLeafNode(lv_GREATERTHAN_2_0, grammarAccess.getCompEnumAccess().getGREATERTHANGreaterKeyword_1_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCompEnumRule());
                    						}
                    						setWithLastConsumed(current, "GREATERTHAN", lv_GREATERTHAN_2_0, "greater");
                    					

                    }


                    }

                    otherlv_3=(Token)match(input,22,FOLLOW_2); 

                    				newLeafNode(otherlv_3, grammarAccess.getCompEnumAccess().getThanKeyword_1_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:509:3: ( ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than' )
                    {
                    // InternalMyDsl.g:509:3: ( ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than' )
                    // InternalMyDsl.g:510:4: ( (lv_LESSTHAN_4_0= 'less' ) ) otherlv_5= 'than'
                    {
                    // InternalMyDsl.g:510:4: ( (lv_LESSTHAN_4_0= 'less' ) )
                    // InternalMyDsl.g:511:5: (lv_LESSTHAN_4_0= 'less' )
                    {
                    // InternalMyDsl.g:511:5: (lv_LESSTHAN_4_0= 'less' )
                    // InternalMyDsl.g:512:6: lv_LESSTHAN_4_0= 'less'
                    {
                    lv_LESSTHAN_4_0=(Token)match(input,23,FOLLOW_11); 

                    						newLeafNode(lv_LESSTHAN_4_0, grammarAccess.getCompEnumAccess().getLESSTHANLessKeyword_2_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCompEnumRule());
                    						}
                    						setWithLastConsumed(current, "LESSTHAN", lv_LESSTHAN_4_0, "less");
                    					

                    }


                    }

                    otherlv_5=(Token)match(input,22,FOLLOW_2); 

                    				newLeafNode(otherlv_5, grammarAccess.getCompEnumAccess().getThanKeyword_2_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCompEnum"


    // $ANTLR start "entryRuleScenario"
    // InternalMyDsl.g:533:1: entryRuleScenario returns [EObject current=null] : iv_ruleScenario= ruleScenario EOF ;
    public final EObject entryRuleScenario() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleScenario = null;


        try {
            // InternalMyDsl.g:533:49: (iv_ruleScenario= ruleScenario EOF )
            // InternalMyDsl.g:534:2: iv_ruleScenario= ruleScenario EOF
            {
             newCompositeNode(grammarAccess.getScenarioRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleScenario=ruleScenario();

            state._fsp--;

             current =iv_ruleScenario; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleScenario"


    // $ANTLR start "ruleScenario"
    // InternalMyDsl.g:540:1: ruleScenario returns [EObject current=null] : (otherlv_0= 'Scenario:' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= 'Given' ( (lv_stateSteps_3_0= ruleStateStep ) ) (otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) ) )* otherlv_6= 'When' ( (lv_actionSteps_7_0= ruleActionStep ) ) (otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) ) )* otherlv_10= 'Then' ( (lv_stateSteps_11_0= ruleStateStep ) ) (otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) ) )* ) ;
    public final EObject ruleScenario() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_title_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Token otherlv_12=null;
        EObject lv_stateSteps_3_0 = null;

        EObject lv_stateSteps_5_0 = null;

        EObject lv_actionSteps_7_0 = null;

        EObject lv_actionSteps_9_0 = null;

        EObject lv_stateSteps_11_0 = null;

        EObject lv_stateSteps_13_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:546:2: ( (otherlv_0= 'Scenario:' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= 'Given' ( (lv_stateSteps_3_0= ruleStateStep ) ) (otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) ) )* otherlv_6= 'When' ( (lv_actionSteps_7_0= ruleActionStep ) ) (otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) ) )* otherlv_10= 'Then' ( (lv_stateSteps_11_0= ruleStateStep ) ) (otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) ) )* ) )
            // InternalMyDsl.g:547:2: (otherlv_0= 'Scenario:' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= 'Given' ( (lv_stateSteps_3_0= ruleStateStep ) ) (otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) ) )* otherlv_6= 'When' ( (lv_actionSteps_7_0= ruleActionStep ) ) (otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) ) )* otherlv_10= 'Then' ( (lv_stateSteps_11_0= ruleStateStep ) ) (otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) ) )* )
            {
            // InternalMyDsl.g:547:2: (otherlv_0= 'Scenario:' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= 'Given' ( (lv_stateSteps_3_0= ruleStateStep ) ) (otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) ) )* otherlv_6= 'When' ( (lv_actionSteps_7_0= ruleActionStep ) ) (otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) ) )* otherlv_10= 'Then' ( (lv_stateSteps_11_0= ruleStateStep ) ) (otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) ) )* )
            // InternalMyDsl.g:548:3: otherlv_0= 'Scenario:' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= 'Given' ( (lv_stateSteps_3_0= ruleStateStep ) ) (otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) ) )* otherlv_6= 'When' ( (lv_actionSteps_7_0= ruleActionStep ) ) (otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) ) )* otherlv_10= 'Then' ( (lv_stateSteps_11_0= ruleStateStep ) ) (otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) ) )*
            {
            otherlv_0=(Token)match(input,24,FOLLOW_12); 

            			newLeafNode(otherlv_0, grammarAccess.getScenarioAccess().getScenarioKeyword_0());
            		
            // InternalMyDsl.g:552:3: ( (lv_title_1_0= RULE_STRING ) )
            // InternalMyDsl.g:553:4: (lv_title_1_0= RULE_STRING )
            {
            // InternalMyDsl.g:553:4: (lv_title_1_0= RULE_STRING )
            // InternalMyDsl.g:554:5: lv_title_1_0= RULE_STRING
            {
            lv_title_1_0=(Token)match(input,RULE_STRING,FOLLOW_13); 

            					newLeafNode(lv_title_1_0, grammarAccess.getScenarioAccess().getTitleSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getScenarioRule());
            					}
            					setWithLastConsumed(
            						current,
            						"title",
            						lv_title_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,25,FOLLOW_14); 

            			newLeafNode(otherlv_2, grammarAccess.getScenarioAccess().getGivenKeyword_2());
            		
            // InternalMyDsl.g:574:3: ( (lv_stateSteps_3_0= ruleStateStep ) )
            // InternalMyDsl.g:575:4: (lv_stateSteps_3_0= ruleStateStep )
            {
            // InternalMyDsl.g:575:4: (lv_stateSteps_3_0= ruleStateStep )
            // InternalMyDsl.g:576:5: lv_stateSteps_3_0= ruleStateStep
            {

            					newCompositeNode(grammarAccess.getScenarioAccess().getStateStepsStateStepParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_15);
            lv_stateSteps_3_0=ruleStateStep();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScenarioRule());
            					}
            					add(
            						current,
            						"stateSteps",
            						lv_stateSteps_3_0,
            						"org.xtext.example.mydsl.MyDsl.StateStep");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:593:3: (otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==26) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalMyDsl.g:594:4: otherlv_4= 'And' ( (lv_stateSteps_5_0= ruleStateStep ) )
            	    {
            	    otherlv_4=(Token)match(input,26,FOLLOW_14); 

            	    				newLeafNode(otherlv_4, grammarAccess.getScenarioAccess().getAndKeyword_4_0());
            	    			
            	    // InternalMyDsl.g:598:4: ( (lv_stateSteps_5_0= ruleStateStep ) )
            	    // InternalMyDsl.g:599:5: (lv_stateSteps_5_0= ruleStateStep )
            	    {
            	    // InternalMyDsl.g:599:5: (lv_stateSteps_5_0= ruleStateStep )
            	    // InternalMyDsl.g:600:6: lv_stateSteps_5_0= ruleStateStep
            	    {

            	    						newCompositeNode(grammarAccess.getScenarioAccess().getStateStepsStateStepParserRuleCall_4_1_0());
            	    					
            	    pushFollow(FOLLOW_15);
            	    lv_stateSteps_5_0=ruleStateStep();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getScenarioRule());
            	    						}
            	    						add(
            	    							current,
            	    							"stateSteps",
            	    							lv_stateSteps_5_0,
            	    							"org.xtext.example.mydsl.MyDsl.StateStep");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_6=(Token)match(input,27,FOLLOW_14); 

            			newLeafNode(otherlv_6, grammarAccess.getScenarioAccess().getWhenKeyword_5());
            		
            // InternalMyDsl.g:622:3: ( (lv_actionSteps_7_0= ruleActionStep ) )
            // InternalMyDsl.g:623:4: (lv_actionSteps_7_0= ruleActionStep )
            {
            // InternalMyDsl.g:623:4: (lv_actionSteps_7_0= ruleActionStep )
            // InternalMyDsl.g:624:5: lv_actionSteps_7_0= ruleActionStep
            {

            					newCompositeNode(grammarAccess.getScenarioAccess().getActionStepsActionStepParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_16);
            lv_actionSteps_7_0=ruleActionStep();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScenarioRule());
            					}
            					add(
            						current,
            						"actionSteps",
            						lv_actionSteps_7_0,
            						"org.xtext.example.mydsl.MyDsl.ActionStep");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:641:3: (otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) ) )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( (LA10_0==26) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalMyDsl.g:642:4: otherlv_8= 'And' ( (lv_actionSteps_9_0= ruleActionStep ) )
            	    {
            	    otherlv_8=(Token)match(input,26,FOLLOW_14); 

            	    				newLeafNode(otherlv_8, grammarAccess.getScenarioAccess().getAndKeyword_7_0());
            	    			
            	    // InternalMyDsl.g:646:4: ( (lv_actionSteps_9_0= ruleActionStep ) )
            	    // InternalMyDsl.g:647:5: (lv_actionSteps_9_0= ruleActionStep )
            	    {
            	    // InternalMyDsl.g:647:5: (lv_actionSteps_9_0= ruleActionStep )
            	    // InternalMyDsl.g:648:6: lv_actionSteps_9_0= ruleActionStep
            	    {

            	    						newCompositeNode(grammarAccess.getScenarioAccess().getActionStepsActionStepParserRuleCall_7_1_0());
            	    					
            	    pushFollow(FOLLOW_16);
            	    lv_actionSteps_9_0=ruleActionStep();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getScenarioRule());
            	    						}
            	    						add(
            	    							current,
            	    							"actionSteps",
            	    							lv_actionSteps_9_0,
            	    							"org.xtext.example.mydsl.MyDsl.ActionStep");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

            otherlv_10=(Token)match(input,28,FOLLOW_14); 

            			newLeafNode(otherlv_10, grammarAccess.getScenarioAccess().getThenKeyword_8());
            		
            // InternalMyDsl.g:670:3: ( (lv_stateSteps_11_0= ruleStateStep ) )
            // InternalMyDsl.g:671:4: (lv_stateSteps_11_0= ruleStateStep )
            {
            // InternalMyDsl.g:671:4: (lv_stateSteps_11_0= ruleStateStep )
            // InternalMyDsl.g:672:5: lv_stateSteps_11_0= ruleStateStep
            {

            					newCompositeNode(grammarAccess.getScenarioAccess().getStateStepsStateStepParserRuleCall_9_0());
            				
            pushFollow(FOLLOW_17);
            lv_stateSteps_11_0=ruleStateStep();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScenarioRule());
            					}
            					add(
            						current,
            						"stateSteps",
            						lv_stateSteps_11_0,
            						"org.xtext.example.mydsl.MyDsl.StateStep");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:689:3: (otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) ) )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==26) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalMyDsl.g:690:4: otherlv_12= 'And' ( (lv_stateSteps_13_0= ruleStateStep ) )
            	    {
            	    otherlv_12=(Token)match(input,26,FOLLOW_14); 

            	    				newLeafNode(otherlv_12, grammarAccess.getScenarioAccess().getAndKeyword_10_0());
            	    			
            	    // InternalMyDsl.g:694:4: ( (lv_stateSteps_13_0= ruleStateStep ) )
            	    // InternalMyDsl.g:695:5: (lv_stateSteps_13_0= ruleStateStep )
            	    {
            	    // InternalMyDsl.g:695:5: (lv_stateSteps_13_0= ruleStateStep )
            	    // InternalMyDsl.g:696:6: lv_stateSteps_13_0= ruleStateStep
            	    {

            	    						newCompositeNode(grammarAccess.getScenarioAccess().getStateStepsStateStepParserRuleCall_10_1_0());
            	    					
            	    pushFollow(FOLLOW_17);
            	    lv_stateSteps_13_0=ruleStateStep();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getScenarioRule());
            	    						}
            	    						add(
            	    							current,
            	    							"stateSteps",
            	    							lv_stateSteps_13_0,
            	    							"org.xtext.example.mydsl.MyDsl.StateStep");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleScenario"


    // $ANTLR start "entryRuleStateStep"
    // InternalMyDsl.g:718:1: entryRuleStateStep returns [EObject current=null] : iv_ruleStateStep= ruleStateStep EOF ;
    public final EObject entryRuleStateStep() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStateStep = null;


        try {
            // InternalMyDsl.g:718:50: (iv_ruleStateStep= ruleStateStep EOF )
            // InternalMyDsl.g:719:2: iv_ruleStateStep= ruleStateStep EOF
            {
             newCompositeNode(grammarAccess.getStateStepRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStateStep=ruleStateStep();

            state._fsp--;

             current =iv_ruleStateStep; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStateStep"


    // $ANTLR start "ruleStateStep"
    // InternalMyDsl.g:725:1: ruleStateStep returns [EObject current=null] : (this_EntityStateStep_0= ruleEntityStateStep | this_PropertyStateStep_1= rulePropertyStateStep ) ;
    public final EObject ruleStateStep() throws RecognitionException {
        EObject current = null;

        EObject this_EntityStateStep_0 = null;

        EObject this_PropertyStateStep_1 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:731:2: ( (this_EntityStateStep_0= ruleEntityStateStep | this_PropertyStateStep_1= rulePropertyStateStep ) )
            // InternalMyDsl.g:732:2: (this_EntityStateStep_0= ruleEntityStateStep | this_PropertyStateStep_1= rulePropertyStateStep )
            {
            // InternalMyDsl.g:732:2: (this_EntityStateStep_0= ruleEntityStateStep | this_PropertyStateStep_1= rulePropertyStateStep )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==29) ) {
                int LA12_1 = input.LA(2);

                if ( (LA12_1==RULE_ID) ) {
                    alt12=1;
                }
                else if ( (LA12_1==31) ) {
                    alt12=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 12, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalMyDsl.g:733:3: this_EntityStateStep_0= ruleEntityStateStep
                    {

                    			newCompositeNode(grammarAccess.getStateStepAccess().getEntityStateStepParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_EntityStateStep_0=ruleEntityStateStep();

                    state._fsp--;


                    			current = this_EntityStateStep_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:742:3: this_PropertyStateStep_1= rulePropertyStateStep
                    {

                    			newCompositeNode(grammarAccess.getStateStepAccess().getPropertyStateStepParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_PropertyStateStep_1=rulePropertyStateStep();

                    state._fsp--;


                    			current = this_PropertyStateStep_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStateStep"


    // $ANTLR start "entryRuleEntityStateStep"
    // InternalMyDsl.g:754:1: entryRuleEntityStateStep returns [EObject current=null] : iv_ruleEntityStateStep= ruleEntityStateStep EOF ;
    public final EObject entryRuleEntityStateStep() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEntityStateStep = null;


        try {
            // InternalMyDsl.g:754:56: (iv_ruleEntityStateStep= ruleEntityStateStep EOF )
            // InternalMyDsl.g:755:2: iv_ruleEntityStateStep= ruleEntityStateStep EOF
            {
             newCompositeNode(grammarAccess.getEntityStateStepRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEntityStateStep=ruleEntityStateStep();

            state._fsp--;

             current =iv_ruleEntityStateStep; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEntityStateStep"


    // $ANTLR start "ruleEntityStateStep"
    // InternalMyDsl.g:761:1: ruleEntityStateStep returns [EObject current=null] : (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'is' ( (otherlv_4= RULE_ID ) ) ) ;
    public final EObject ruleEntityStateStep() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalMyDsl.g:767:2: ( (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'is' ( (otherlv_4= RULE_ID ) ) ) )
            // InternalMyDsl.g:768:2: (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'is' ( (otherlv_4= RULE_ID ) ) )
            {
            // InternalMyDsl.g:768:2: (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'is' ( (otherlv_4= RULE_ID ) ) )
            // InternalMyDsl.g:769:3: otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'is' ( (otherlv_4= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,29,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getEntityStateStepAccess().getTheKeyword_0());
            		
            // InternalMyDsl.g:773:3: ( (otherlv_1= RULE_ID ) )
            // InternalMyDsl.g:774:4: (otherlv_1= RULE_ID )
            {
            // InternalMyDsl.g:774:4: (otherlv_1= RULE_ID )
            // InternalMyDsl.g:775:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEntityStateStepRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_1, grammarAccess.getEntityStateStepAccess().getEntity_stateStepEntityDefCrossReference_1_0());
            				

            }


            }

            // InternalMyDsl.g:786:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalMyDsl.g:787:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalMyDsl.g:787:4: (lv_name_2_0= RULE_STRING )
            // InternalMyDsl.g:788:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_18); 

            					newLeafNode(lv_name_2_0, grammarAccess.getEntityStateStepAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEntityStateStepRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,30,FOLLOW_3); 

            			newLeafNode(otherlv_3, grammarAccess.getEntityStateStepAccess().getIsKeyword_3());
            		
            // InternalMyDsl.g:808:3: ( (otherlv_4= RULE_ID ) )
            // InternalMyDsl.g:809:4: (otherlv_4= RULE_ID )
            {
            // InternalMyDsl.g:809:4: (otherlv_4= RULE_ID )
            // InternalMyDsl.g:810:5: otherlv_4= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEntityStateStepRule());
            					}
            				
            otherlv_4=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_4, grammarAccess.getEntityStateStepAccess().getStateStateDefCrossReference_4_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEntityStateStep"


    // $ANTLR start "entryRulePropertyStateStep"
    // InternalMyDsl.g:825:1: entryRulePropertyStateStep returns [EObject current=null] : iv_rulePropertyStateStep= rulePropertyStateStep EOF ;
    public final EObject entryRulePropertyStateStep() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePropertyStateStep = null;


        try {
            // InternalMyDsl.g:825:58: (iv_rulePropertyStateStep= rulePropertyStateStep EOF )
            // InternalMyDsl.g:826:2: iv_rulePropertyStateStep= rulePropertyStateStep EOF
            {
             newCompositeNode(grammarAccess.getPropertyStateStepRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePropertyStateStep=rulePropertyStateStep();

            state._fsp--;

             current =iv_rulePropertyStateStep; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePropertyStateStep"


    // $ANTLR start "rulePropertyStateStep"
    // InternalMyDsl.g:832:1: rulePropertyStateStep returns [EObject current=null] : (otherlv_0= 'the' otherlv_1= 'property' ( (otherlv_2= RULE_ID ) ) otherlv_3= 'of' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name_6_0= RULE_STRING ) ) otherlv_7= 'is' ( (lv_comp_8_0= ruleCompEnum ) )? ( (lv_value_9_0= RULE_STRING ) ) ) ;
    public final EObject rulePropertyStateStep() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_name_6_0=null;
        Token otherlv_7=null;
        Token lv_value_9_0=null;
        EObject lv_comp_8_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:838:2: ( (otherlv_0= 'the' otherlv_1= 'property' ( (otherlv_2= RULE_ID ) ) otherlv_3= 'of' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name_6_0= RULE_STRING ) ) otherlv_7= 'is' ( (lv_comp_8_0= ruleCompEnum ) )? ( (lv_value_9_0= RULE_STRING ) ) ) )
            // InternalMyDsl.g:839:2: (otherlv_0= 'the' otherlv_1= 'property' ( (otherlv_2= RULE_ID ) ) otherlv_3= 'of' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name_6_0= RULE_STRING ) ) otherlv_7= 'is' ( (lv_comp_8_0= ruleCompEnum ) )? ( (lv_value_9_0= RULE_STRING ) ) )
            {
            // InternalMyDsl.g:839:2: (otherlv_0= 'the' otherlv_1= 'property' ( (otherlv_2= RULE_ID ) ) otherlv_3= 'of' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name_6_0= RULE_STRING ) ) otherlv_7= 'is' ( (lv_comp_8_0= ruleCompEnum ) )? ( (lv_value_9_0= RULE_STRING ) ) )
            // InternalMyDsl.g:840:3: otherlv_0= 'the' otherlv_1= 'property' ( (otherlv_2= RULE_ID ) ) otherlv_3= 'of' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name_6_0= RULE_STRING ) ) otherlv_7= 'is' ( (lv_comp_8_0= ruleCompEnum ) )? ( (lv_value_9_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,29,FOLLOW_19); 

            			newLeafNode(otherlv_0, grammarAccess.getPropertyStateStepAccess().getTheKeyword_0());
            		
            otherlv_1=(Token)match(input,31,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getPropertyStateStepAccess().getPropertyKeyword_1());
            		
            // InternalMyDsl.g:848:3: ( (otherlv_2= RULE_ID ) )
            // InternalMyDsl.g:849:4: (otherlv_2= RULE_ID )
            {
            // InternalMyDsl.g:849:4: (otherlv_2= RULE_ID )
            // InternalMyDsl.g:850:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPropertyStateStepRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_20); 

            					newLeafNode(otherlv_2, grammarAccess.getPropertyStateStepAccess().getPropertyPropertyDefCrossReference_2_0());
            				

            }


            }

            otherlv_3=(Token)match(input,32,FOLLOW_14); 

            			newLeafNode(otherlv_3, grammarAccess.getPropertyStateStepAccess().getOfKeyword_3());
            		
            otherlv_4=(Token)match(input,29,FOLLOW_3); 

            			newLeafNode(otherlv_4, grammarAccess.getPropertyStateStepAccess().getTheKeyword_4());
            		
            // InternalMyDsl.g:869:3: ( (otherlv_5= RULE_ID ) )
            // InternalMyDsl.g:870:4: (otherlv_5= RULE_ID )
            {
            // InternalMyDsl.g:870:4: (otherlv_5= RULE_ID )
            // InternalMyDsl.g:871:5: otherlv_5= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPropertyStateStepRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_5, grammarAccess.getPropertyStateStepAccess().getEntity_PropStateStepEntityDefCrossReference_5_0());
            				

            }


            }

            // InternalMyDsl.g:882:3: ( (lv_name_6_0= RULE_STRING ) )
            // InternalMyDsl.g:883:4: (lv_name_6_0= RULE_STRING )
            {
            // InternalMyDsl.g:883:4: (lv_name_6_0= RULE_STRING )
            // InternalMyDsl.g:884:5: lv_name_6_0= RULE_STRING
            {
            lv_name_6_0=(Token)match(input,RULE_STRING,FOLLOW_18); 

            					newLeafNode(lv_name_6_0, grammarAccess.getPropertyStateStepAccess().getNameSTRINGTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPropertyStateStepRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_6_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_7=(Token)match(input,30,FOLLOW_21); 

            			newLeafNode(otherlv_7, grammarAccess.getPropertyStateStepAccess().getIsKeyword_7());
            		
            // InternalMyDsl.g:904:3: ( (lv_comp_8_0= ruleCompEnum ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==19||LA13_0==21||LA13_0==23) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalMyDsl.g:905:4: (lv_comp_8_0= ruleCompEnum )
                    {
                    // InternalMyDsl.g:905:4: (lv_comp_8_0= ruleCompEnum )
                    // InternalMyDsl.g:906:5: lv_comp_8_0= ruleCompEnum
                    {

                    					newCompositeNode(grammarAccess.getPropertyStateStepAccess().getCompCompEnumParserRuleCall_8_0());
                    				
                    pushFollow(FOLLOW_12);
                    lv_comp_8_0=ruleCompEnum();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getPropertyStateStepRule());
                    					}
                    					set(
                    						current,
                    						"comp",
                    						lv_comp_8_0,
                    						"org.xtext.example.mydsl.MyDsl.CompEnum");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalMyDsl.g:923:3: ( (lv_value_9_0= RULE_STRING ) )
            // InternalMyDsl.g:924:4: (lv_value_9_0= RULE_STRING )
            {
            // InternalMyDsl.g:924:4: (lv_value_9_0= RULE_STRING )
            // InternalMyDsl.g:925:5: lv_value_9_0= RULE_STRING
            {
            lv_value_9_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_value_9_0, grammarAccess.getPropertyStateStepAccess().getValueSTRINGTerminalRuleCall_9_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPropertyStateStepRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_9_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePropertyStateStep"


    // $ANTLR start "entryRuleActionStep"
    // InternalMyDsl.g:945:1: entryRuleActionStep returns [EObject current=null] : iv_ruleActionStep= ruleActionStep EOF ;
    public final EObject entryRuleActionStep() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleActionStep = null;


        try {
            // InternalMyDsl.g:945:51: (iv_ruleActionStep= ruleActionStep EOF )
            // InternalMyDsl.g:946:2: iv_ruleActionStep= ruleActionStep EOF
            {
             newCompositeNode(grammarAccess.getActionStepRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleActionStep=ruleActionStep();

            state._fsp--;

             current =iv_ruleActionStep; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleActionStep"


    // $ANTLR start "ruleActionStep"
    // InternalMyDsl.g:952:1: ruleActionStep returns [EObject current=null] : ( ( (lv_prefix_0_0= ruleActionStepPrefix ) ) ( ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) ) )? ) ;
    public final EObject ruleActionStep() throws RecognitionException {
        EObject current = null;

        EObject lv_prefix_0_0 = null;

        EObject lv_complement_1_1 = null;

        EObject lv_complement_1_2 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:958:2: ( ( ( (lv_prefix_0_0= ruleActionStepPrefix ) ) ( ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) ) )? ) )
            // InternalMyDsl.g:959:2: ( ( (lv_prefix_0_0= ruleActionStepPrefix ) ) ( ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) ) )? )
            {
            // InternalMyDsl.g:959:2: ( ( (lv_prefix_0_0= ruleActionStepPrefix ) ) ( ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) ) )? )
            // InternalMyDsl.g:960:3: ( (lv_prefix_0_0= ruleActionStepPrefix ) ) ( ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) ) )?
            {
            // InternalMyDsl.g:960:3: ( (lv_prefix_0_0= ruleActionStepPrefix ) )
            // InternalMyDsl.g:961:4: (lv_prefix_0_0= ruleActionStepPrefix )
            {
            // InternalMyDsl.g:961:4: (lv_prefix_0_0= ruleActionStepPrefix )
            // InternalMyDsl.g:962:5: lv_prefix_0_0= ruleActionStepPrefix
            {

            					newCompositeNode(grammarAccess.getActionStepAccess().getPrefixActionStepPrefixParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_22);
            lv_prefix_0_0=ruleActionStepPrefix();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getActionStepRule());
            					}
            					set(
            						current,
            						"prefix",
            						lv_prefix_0_0,
            						"org.xtext.example.mydsl.MyDsl.ActionStepPrefix");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:979:3: ( ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==20||LA15_0==29) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalMyDsl.g:980:4: ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) )
                    {
                    // InternalMyDsl.g:980:4: ( (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 ) )
                    // InternalMyDsl.g:981:5: (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 )
                    {
                    // InternalMyDsl.g:981:5: (lv_complement_1_1= ruleComplementActionStep1 | lv_complement_1_2= ruleComplementActionStep2 )
                    int alt14=2;
                    int LA14_0 = input.LA(1);

                    if ( (LA14_0==29) ) {
                        alt14=1;
                    }
                    else if ( (LA14_0==20) ) {
                        alt14=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 14, 0, input);

                        throw nvae;
                    }
                    switch (alt14) {
                        case 1 :
                            // InternalMyDsl.g:982:6: lv_complement_1_1= ruleComplementActionStep1
                            {

                            						newCompositeNode(grammarAccess.getActionStepAccess().getComplementComplementActionStep1ParserRuleCall_1_0_0());
                            					
                            pushFollow(FOLLOW_2);
                            lv_complement_1_1=ruleComplementActionStep1();

                            state._fsp--;


                            						if (current==null) {
                            							current = createModelElementForParent(grammarAccess.getActionStepRule());
                            						}
                            						set(
                            							current,
                            							"complement",
                            							lv_complement_1_1,
                            							"org.xtext.example.mydsl.MyDsl.ComplementActionStep1");
                            						afterParserOrEnumRuleCall();
                            					

                            }
                            break;
                        case 2 :
                            // InternalMyDsl.g:998:6: lv_complement_1_2= ruleComplementActionStep2
                            {

                            						newCompositeNode(grammarAccess.getActionStepAccess().getComplementComplementActionStep2ParserRuleCall_1_0_1());
                            					
                            pushFollow(FOLLOW_2);
                            lv_complement_1_2=ruleComplementActionStep2();

                            state._fsp--;


                            						if (current==null) {
                            							current = createModelElementForParent(grammarAccess.getActionStepRule());
                            						}
                            						set(
                            							current,
                            							"complement",
                            							lv_complement_1_2,
                            							"org.xtext.example.mydsl.MyDsl.ComplementActionStep2");
                            						afterParserOrEnumRuleCall();
                            					

                            }
                            break;

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActionStep"


    // $ANTLR start "entryRuleActionStepPrefix"
    // InternalMyDsl.g:1020:1: entryRuleActionStepPrefix returns [EObject current=null] : iv_ruleActionStepPrefix= ruleActionStepPrefix EOF ;
    public final EObject entryRuleActionStepPrefix() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleActionStepPrefix = null;


        try {
            // InternalMyDsl.g:1020:57: (iv_ruleActionStepPrefix= ruleActionStepPrefix EOF )
            // InternalMyDsl.g:1021:2: iv_ruleActionStepPrefix= ruleActionStepPrefix EOF
            {
             newCompositeNode(grammarAccess.getActionStepPrefixRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleActionStepPrefix=ruleActionStepPrefix();

            state._fsp--;

             current =iv_ruleActionStepPrefix; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleActionStepPrefix"


    // $ANTLR start "ruleActionStepPrefix"
    // InternalMyDsl.g:1027:1: ruleActionStepPrefix returns [EObject current=null] : (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) ( (otherlv_3= RULE_ID ) ) ) ;
    public final EObject ruleActionStepPrefix() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1033:2: ( (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) ( (otherlv_3= RULE_ID ) ) ) )
            // InternalMyDsl.g:1034:2: (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) ( (otherlv_3= RULE_ID ) ) )
            {
            // InternalMyDsl.g:1034:2: (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) ( (otherlv_3= RULE_ID ) ) )
            // InternalMyDsl.g:1035:3: otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_STRING ) ) ( (otherlv_3= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,29,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getActionStepPrefixAccess().getTheKeyword_0());
            		
            // InternalMyDsl.g:1039:3: ( (otherlv_1= RULE_ID ) )
            // InternalMyDsl.g:1040:4: (otherlv_1= RULE_ID )
            {
            // InternalMyDsl.g:1040:4: (otherlv_1= RULE_ID )
            // InternalMyDsl.g:1041:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getActionStepPrefixRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_1, grammarAccess.getActionStepPrefixAccess().getEntity_ActStepEntityDefCrossReference_1_0());
            				

            }


            }

            // InternalMyDsl.g:1052:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalMyDsl.g:1053:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalMyDsl.g:1053:4: (lv_name_2_0= RULE_STRING )
            // InternalMyDsl.g:1054:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_3); 

            					newLeafNode(lv_name_2_0, grammarAccess.getActionStepPrefixAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getActionStepPrefixRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalMyDsl.g:1070:3: ( (otherlv_3= RULE_ID ) )
            // InternalMyDsl.g:1071:4: (otherlv_3= RULE_ID )
            {
            // InternalMyDsl.g:1071:4: (otherlv_3= RULE_ID )
            // InternalMyDsl.g:1072:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getActionStepPrefixRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_3, grammarAccess.getActionStepPrefixAccess().getActionActionDefCrossReference_3_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActionStepPrefix"


    // $ANTLR start "entryRuleComplementActionStep1"
    // InternalMyDsl.g:1087:1: entryRuleComplementActionStep1 returns [EObject current=null] : iv_ruleComplementActionStep1= ruleComplementActionStep1 EOF ;
    public final EObject entryRuleComplementActionStep1() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComplementActionStep1 = null;


        try {
            // InternalMyDsl.g:1087:62: (iv_ruleComplementActionStep1= ruleComplementActionStep1 EOF )
            // InternalMyDsl.g:1088:2: iv_ruleComplementActionStep1= ruleComplementActionStep1 EOF
            {
             newCompositeNode(grammarAccess.getComplementActionStep1Rule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComplementActionStep1=ruleComplementActionStep1();

            state._fsp--;

             current =iv_ruleComplementActionStep1; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComplementActionStep1"


    // $ANTLR start "ruleComplementActionStep1"
    // InternalMyDsl.g:1094:1: ruleComplementActionStep1 returns [EObject current=null] : (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name1_2_0= RULE_STRING ) ) (otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) ) )? (otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) ) )? ) ;
    public final EObject ruleComplementActionStep1() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name1_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_name2_6_0=null;
        Token otherlv_7=null;
        Token lv_value_8_0=null;
        Token otherlv_9=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1100:2: ( (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name1_2_0= RULE_STRING ) ) (otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) ) )? (otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) ) )? ) )
            // InternalMyDsl.g:1101:2: (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name1_2_0= RULE_STRING ) ) (otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) ) )? (otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) ) )? )
            {
            // InternalMyDsl.g:1101:2: (otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name1_2_0= RULE_STRING ) ) (otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) ) )? (otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) ) )? )
            // InternalMyDsl.g:1102:3: otherlv_0= 'the' ( (otherlv_1= RULE_ID ) ) ( (lv_name1_2_0= RULE_STRING ) ) (otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) ) )? (otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) ) )?
            {
            otherlv_0=(Token)match(input,29,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getComplementActionStep1Access().getTheKeyword_0());
            		
            // InternalMyDsl.g:1106:3: ( (otherlv_1= RULE_ID ) )
            // InternalMyDsl.g:1107:4: (otherlv_1= RULE_ID )
            {
            // InternalMyDsl.g:1107:4: (otherlv_1= RULE_ID )
            // InternalMyDsl.g:1108:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComplementActionStep1Rule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_1, grammarAccess.getComplementActionStep1Access().getEntity1EntityDefCrossReference_1_0());
            				

            }


            }

            // InternalMyDsl.g:1119:3: ( (lv_name1_2_0= RULE_STRING ) )
            // InternalMyDsl.g:1120:4: (lv_name1_2_0= RULE_STRING )
            {
            // InternalMyDsl.g:1120:4: (lv_name1_2_0= RULE_STRING )
            // InternalMyDsl.g:1121:5: lv_name1_2_0= RULE_STRING
            {
            lv_name1_2_0=(Token)match(input,RULE_STRING,FOLLOW_23); 

            					newLeafNode(lv_name1_2_0, grammarAccess.getComplementActionStep1Access().getName1STRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComplementActionStep1Rule());
            					}
            					setWithLastConsumed(
            						current,
            						"name1",
            						lv_name1_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalMyDsl.g:1137:3: (otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) ) )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==20) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalMyDsl.g:1138:4: otherlv_3= 'to' otherlv_4= 'the' ( (otherlv_5= RULE_ID ) ) ( (lv_name2_6_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,20,FOLLOW_14); 

                    				newLeafNode(otherlv_3, grammarAccess.getComplementActionStep1Access().getToKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,29,FOLLOW_3); 

                    				newLeafNode(otherlv_4, grammarAccess.getComplementActionStep1Access().getTheKeyword_3_1());
                    			
                    // InternalMyDsl.g:1146:4: ( (otherlv_5= RULE_ID ) )
                    // InternalMyDsl.g:1147:5: (otherlv_5= RULE_ID )
                    {
                    // InternalMyDsl.g:1147:5: (otherlv_5= RULE_ID )
                    // InternalMyDsl.g:1148:6: otherlv_5= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComplementActionStep1Rule());
                    						}
                    					
                    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_12); 

                    						newLeafNode(otherlv_5, grammarAccess.getComplementActionStep1Access().getEntity2EntityDefCrossReference_3_2_0());
                    					

                    }


                    }

                    // InternalMyDsl.g:1159:4: ( (lv_name2_6_0= RULE_STRING ) )
                    // InternalMyDsl.g:1160:5: (lv_name2_6_0= RULE_STRING )
                    {
                    // InternalMyDsl.g:1160:5: (lv_name2_6_0= RULE_STRING )
                    // InternalMyDsl.g:1161:6: lv_name2_6_0= RULE_STRING
                    {
                    lv_name2_6_0=(Token)match(input,RULE_STRING,FOLLOW_24); 

                    						newLeafNode(lv_name2_6_0, grammarAccess.getComplementActionStep1Access().getName2STRINGTerminalRuleCall_3_3_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComplementActionStep1Rule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"name2",
                    							lv_name2_6_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalMyDsl.g:1178:3: (otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==33) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalMyDsl.g:1179:4: otherlv_7= 'with' ( (lv_value_8_0= RULE_STRING ) ) ( (otherlv_9= RULE_ID ) )
                    {
                    otherlv_7=(Token)match(input,33,FOLLOW_12); 

                    				newLeafNode(otherlv_7, grammarAccess.getComplementActionStep1Access().getWithKeyword_4_0());
                    			
                    // InternalMyDsl.g:1183:4: ( (lv_value_8_0= RULE_STRING ) )
                    // InternalMyDsl.g:1184:5: (lv_value_8_0= RULE_STRING )
                    {
                    // InternalMyDsl.g:1184:5: (lv_value_8_0= RULE_STRING )
                    // InternalMyDsl.g:1185:6: lv_value_8_0= RULE_STRING
                    {
                    lv_value_8_0=(Token)match(input,RULE_STRING,FOLLOW_3); 

                    						newLeafNode(lv_value_8_0, grammarAccess.getComplementActionStep1Access().getValueSTRINGTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComplementActionStep1Rule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"value",
                    							lv_value_8_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }

                    // InternalMyDsl.g:1201:4: ( (otherlv_9= RULE_ID ) )
                    // InternalMyDsl.g:1202:5: (otherlv_9= RULE_ID )
                    {
                    // InternalMyDsl.g:1202:5: (otherlv_9= RULE_ID )
                    // InternalMyDsl.g:1203:6: otherlv_9= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComplementActionStep1Rule());
                    						}
                    					
                    otherlv_9=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_9, grammarAccess.getComplementActionStep1Access().getProperty1PropertyDefCrossReference_4_2_0());
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComplementActionStep1"


    // $ANTLR start "entryRuleComplementActionStep2"
    // InternalMyDsl.g:1219:1: entryRuleComplementActionStep2 returns [EObject current=null] : iv_ruleComplementActionStep2= ruleComplementActionStep2 EOF ;
    public final EObject entryRuleComplementActionStep2() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComplementActionStep2 = null;


        try {
            // InternalMyDsl.g:1219:62: (iv_ruleComplementActionStep2= ruleComplementActionStep2 EOF )
            // InternalMyDsl.g:1220:2: iv_ruleComplementActionStep2= ruleComplementActionStep2 EOF
            {
             newCompositeNode(grammarAccess.getComplementActionStep2Rule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComplementActionStep2=ruleComplementActionStep2();

            state._fsp--;

             current =iv_ruleComplementActionStep2; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComplementActionStep2"


    // $ANTLR start "ruleComplementActionStep2"
    // InternalMyDsl.g:1226:1: ruleComplementActionStep2 returns [EObject current=null] : (otherlv_0= 'to' ( (otherlv_1= RULE_ID ) ) ( (lv_value_2_0= RULE_STRING ) ) (otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) ) )? ) ;
    public final EObject ruleComplementActionStep2() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;
        Token otherlv_3=null;
        Token lv_value2_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1232:2: ( (otherlv_0= 'to' ( (otherlv_1= RULE_ID ) ) ( (lv_value_2_0= RULE_STRING ) ) (otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) ) )? ) )
            // InternalMyDsl.g:1233:2: (otherlv_0= 'to' ( (otherlv_1= RULE_ID ) ) ( (lv_value_2_0= RULE_STRING ) ) (otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) ) )? )
            {
            // InternalMyDsl.g:1233:2: (otherlv_0= 'to' ( (otherlv_1= RULE_ID ) ) ( (lv_value_2_0= RULE_STRING ) ) (otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) ) )? )
            // InternalMyDsl.g:1234:3: otherlv_0= 'to' ( (otherlv_1= RULE_ID ) ) ( (lv_value_2_0= RULE_STRING ) ) (otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) ) )?
            {
            otherlv_0=(Token)match(input,20,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getComplementActionStep2Access().getToKeyword_0());
            		
            // InternalMyDsl.g:1238:3: ( (otherlv_1= RULE_ID ) )
            // InternalMyDsl.g:1239:4: (otherlv_1= RULE_ID )
            {
            // InternalMyDsl.g:1239:4: (otherlv_1= RULE_ID )
            // InternalMyDsl.g:1240:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComplementActionStep2Rule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_1, grammarAccess.getComplementActionStep2Access().getPropertyPropertyDefCrossReference_1_0());
            				

            }


            }

            // InternalMyDsl.g:1251:3: ( (lv_value_2_0= RULE_STRING ) )
            // InternalMyDsl.g:1252:4: (lv_value_2_0= RULE_STRING )
            {
            // InternalMyDsl.g:1252:4: (lv_value_2_0= RULE_STRING )
            // InternalMyDsl.g:1253:5: lv_value_2_0= RULE_STRING
            {
            lv_value_2_0=(Token)match(input,RULE_STRING,FOLLOW_24); 

            					newLeafNode(lv_value_2_0, grammarAccess.getComplementActionStep2Access().getValueSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComplementActionStep2Rule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalMyDsl.g:1269:3: (otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) ) )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==33) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalMyDsl.g:1270:4: otherlv_3= 'with' ( (lv_value2_4_0= RULE_STRING ) ) ( (otherlv_5= RULE_ID ) )
                    {
                    otherlv_3=(Token)match(input,33,FOLLOW_12); 

                    				newLeafNode(otherlv_3, grammarAccess.getComplementActionStep2Access().getWithKeyword_3_0());
                    			
                    // InternalMyDsl.g:1274:4: ( (lv_value2_4_0= RULE_STRING ) )
                    // InternalMyDsl.g:1275:5: (lv_value2_4_0= RULE_STRING )
                    {
                    // InternalMyDsl.g:1275:5: (lv_value2_4_0= RULE_STRING )
                    // InternalMyDsl.g:1276:6: lv_value2_4_0= RULE_STRING
                    {
                    lv_value2_4_0=(Token)match(input,RULE_STRING,FOLLOW_3); 

                    						newLeafNode(lv_value2_4_0, grammarAccess.getComplementActionStep2Access().getValue2STRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComplementActionStep2Rule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"value2",
                    							lv_value2_4_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }

                    // InternalMyDsl.g:1292:4: ( (otherlv_5= RULE_ID ) )
                    // InternalMyDsl.g:1293:5: (otherlv_5= RULE_ID )
                    {
                    // InternalMyDsl.g:1293:5: (otherlv_5= RULE_ID )
                    // InternalMyDsl.g:1294:6: otherlv_5= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComplementActionStep2Rule());
                    						}
                    					
                    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_5, grammarAccess.getComplementActionStep2Access().getProperty2PropertyDefCrossReference_3_2_0());
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComplementActionStep2"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000001001002L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000074000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000078000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000068000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000048000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x000000000C000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000014000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000004000002L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000000A80020L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000020100002L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000200100002L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000200000002L});

}