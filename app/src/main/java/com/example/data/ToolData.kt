package com.example.data

data class AiTool(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val promptTemplate: String,
    val inputLabel: String = "Enter prompt or details",
    val placeholder: String = "Type here..."
)

data class ToolCategory(
    val id: String,
    val name: String,
    val iconName: String,
    val description: String,
    val tools: List<AiTool>
)

object ToolData {
    val categories: List<ToolCategory> = listOf(
        ToolCategory(
            id = "quick_actions",
            name = "Quick Actions",
            iconName = "FlashOn",
            description = "Instant system actions: Alarm, Weather, Call, Notes & Camera",
            tools = listOf(
                AiTool(
                    id = "qa_alarm",
                    title = "Set Smart Alarm & Reminder",
                    description = "Sets intelligent natural-language reminders and alarm schedules.",
                    category = "Quick Actions",
                    promptTemplate = "Set an intelligent alarm and reminder schedule for: {input}"
                ),
                AiTool(
                    id = "qa_weather",
                    title = "Live Weather & Climate AI",
                    description = "Provides live weather forecast, rain risk, and clothing advice.",
                    category = "Quick Actions",
                    promptTemplate = "Give live weather report, temperature forecast (e.g. 32°C), and outfit suggestion for: {input}"
                ),
                AiTool(
                    id = "qa_call",
                    title = "Quick Voice Call Assistant",
                    description = "Drafts call agendas, voice mail notes, and phone call scripts.",
                    category = "Quick Actions",
                    promptTemplate = "Draft a crisp phone call script and talking points for calling: {input}"
                ),
                AiTool(
                    id = "qa_notes",
                    title = "Instant Notes & Speech-to-Text",
                    description = "Captures fast voice/text thoughts into formatted structured notes.",
                    category = "Quick Actions",
                    promptTemplate = "Format these raw thoughts into clean bullet notes with action items:\n\n{input}"
                ),
                AiTool(
                    id = "qa_camera",
                    title = "AI Vision & OCR Scanner",
                    description = "Analyzes photo context, extracts document text, and translates signboards.",
                    category = "Quick Actions",
                    promptTemplate = "Perform AI OCR analysis and document summary for: {input}"
                )
            )
        ),
        ToolCategory(
            id = "jarvis_control",
            name = "JARVIS System Control",
            iconName = "Security",
            description = "Device Info, Battery Health, Storage Cleaner & Network Diagnostics",
            tools = listOf(
                AiTool(
                    id = "jc_device",
                    title = "Device Health & System Info",
                    description = "Monitors CPU usage, RAM utilization, and system hardware status.",
                    category = "JARVIS System Control",
                    promptTemplate = "Analyze device system specs, RAM usage, and performance optimization for: {input}"
                ),
                AiTool(
                    id = "jc_battery",
                    title = "Battery Health Saver",
                    description = "Provides AI power-saving strategies and battery lifecycle advice.",
                    category = "JARVIS System Control",
                    promptTemplate = "Suggest aggressive battery saving and thermal management steps for: {input}"
                ),
                AiTool(
                    id = "jc_storage",
                    title = "Storage Cleaner & Junk Scanner",
                    description = "Identifies duplicate files, cached media, and large temporary files.",
                    category = "JARVIS System Control",
                    promptTemplate = "Provide storage cleaning recommendations and cache removal strategy for: {input}"
                ),
                AiTool(
                    id = "jc_network",
                    title = "Network Speed & Ping Optimizer",
                    description = "Diagnoses Wi-Fi/cellular connection latency and DNS speeds.",
                    category = "JARVIS System Control",
                    promptTemplate = "Analyze network latency, DNS speed, and connection troubleshooting for: {input}"
                )
            )
        ),
        ToolCategory(
            id = "smart_automation",
            name = "Smart Automation",
            iconName = "SmartToy",
            description = "WhatsApp AI Auto-Reply Agent & System Notification Reader",
            tools = listOf(
                AiTool(
                    id = "sa_whatsapp",
                    title = "WhatsApp AI Auto-Reply Agent",
                    description = "Generates automatic polite responses in Hindi, Gujarati, or Hinglish.",
                    category = "Smart Automation",
                    promptTemplate = "Act as WhatsApp Auto-Reply Agent. Draft 3 friendly, polite response options in Hinglish for message:\n\n{input}"
                ),
                AiTool(
                    id = "sa_notifications",
                    title = "Notification Reader & Summarizer",
                    description = "Summarizes incoming app notifications and highlights urgent alerts.",
                    category = "Smart Automation",
                    promptTemplate = "Summarize these incoming notifications and highlight urgent actionable messages:\n\n{input}"
                )
            )
        ),
        ToolCategory(
            id = "code",
            name = "Code & Developer Tools",
            iconName = "Code",
            description = "Code refactoring, debugging, query generation, and test creation",
            tools = listOf(
                AiTool(
                    id = "code_explainer",
                    title = "Code Explainer",
                    description = "Breaks down complex code snippets line-by-line in plain English.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Explain the following code snippet in clear, plain language with line-by-line breakdown:\n\n{input}"
                ),
                AiTool(
                    id = "bug_finder",
                    title = "Bug & Vulnerability Finder",
                    description = "Identifies logical bugs, edge cases, and security vulnerabilities.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Review this code for bugs, edge case failures, memory leaks, and security risks. Provide fixed code:\n\n{input}"
                ),
                AiTool(
                    id = "regex_gen",
                    title = "Regex Pattern Builder",
                    description = "Generates tested Regular Expressions with detailed group explanations.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Create a Regex pattern for: {input}. Include explanation of each capture group and sample matching test cases."
                ),
                AiTool(
                    id = "sql_builder",
                    title = "SQL Query Builder",
                    description = "Converts natural language specifications into optimized SQL queries.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Write an optimized SQL query for: {input}. Explain joins, indexing recommendations, and query performance."
                ),
                AiTool(
                    id = "git_commit",
                    title = "Git Commit Message Generator",
                    description = "Drafts conventional commit messages from git diff or feature notes.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Generate Conventional Commit messages (feat, fix, docs, refactor) for these changes:\n\n{input}"
                ),
                AiTool(
                    id = "api_doc",
                    title = "API Documentation Generator",
                    description = "Creates clean OpenAPI / Swagger markdown docs for code interfaces.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Generate comprehensive Markdown API documentation (endpoints, headers, parameters, response codes) for:\n\n{input}"
                ),
                AiTool(
                    id = "json_formatter",
                    title = "JSON Schema & Sanitizer",
                    description = "Validates, cleans, and builds JSON schema definitions.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Clean, format, and generate a JSON Schema for the following structure or data:\n\n{input}"
                ),
                AiTool(
                    id = "code_refactor",
                    title = "Code Architecture Refactor",
                    description = "Refactors code to adhere to SOLID principles and clean architecture.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Refactor this code to follow clean architecture, modularity, and DRY principles:\n\n{input}"
                ),
                AiTool(
                    id = "unit_test",
                    title = "Unit Test Case Creator",
                    description = "Generates unit test suites with boundary condition checks.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Write complete Unit Tests (JUnit / Jest / pytest depending on language) for:\n\n{input}"
                ),
                AiTool(
                    id = "code_converter",
                    title = "Language Translator (Code)",
                    description = "Translates source code from one language/framework to another.",
                    category = "Code & Developer Tools",
                    promptTemplate = "Convert the following code snippet into Kotlin / Java / Python / TypeScript as specified:\n\n{input}"
                )
            )
        ),
        ToolCategory(
            id = "writing",
            name = "Writing & Content Creation",
            iconName = "Edit",
            description = "Essays, blog posts, copywriting, tone polishing, and emails",
            tools = listOf(
                AiTool(
                    id = "essay_writer",
                    title = "Structured Essay Generator",
                    description = "Drafts well-reasoned essays with thesis statements and arguments.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Draft a structured essay on the topic: {input}. Include thesis, introduction, key argument paragraphs, counter-arguments, and conclusion."
                ),
                AiTool(
                    id = "blog_outline",
                    title = "Blog Post & SEO Outline",
                    description = "Generates high-ranking article outlines with H2/H3 headers.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Create an SEO-optimized blog post outline with H2/H3 headings, target keywords, and intro hook for: {input}"
                ),
                AiTool(
                    id = "email_polisher",
                    title = "Professional Email Writer",
                    description = "Polishes drafts into persuasive, clear business communications.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Transform this draft into a professional, concise, and polite executive email:\n\n{input}"
                ),
                AiTool(
                    id = "grammar_checker",
                    title = "Grammar & Syntax Enhancer",
                    description = "Corrects grammatical errors while preserving author voice.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Proofread and correct grammar, punctuation, sentence flow, and clarity in:\n\n{input}"
                ),
                AiTool(
                    id = "social_caption",
                    title = "Social Media Caption Generator",
                    description = "Crafts engaging captions with hashtags for X, LinkedIn, and Instagram.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Write 3 distinct social media captions (LinkedIn professional, Twitter punchy, Instagram visual) for: {input}"
                ),
                AiTool(
                    id = "headline_gen",
                    title = "Viral Headline Generator",
                    description = "Produces 10 high-clickthrough headlines using psychology hooks.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Generate 10 compelling, click-worthy headlines for content about: {input}"
                ),
                AiTool(
                    id = "paraphraser",
                    title = "Smart Paraphraser & Rewriter",
                    description = "Rewords sentences to avoid plagiarism and boost readability.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Paraphrase the following passage in 3 distinct styles (Academic, Conversational, Punchy):\n\n{input}"
                ),
                AiTool(
                    id = "bullet_summarizer",
                    title = "Executive Summary Engine",
                    description = "Distills long articles and documents into actionable bullet points.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Summarize the key takeaways and actionable insights from this text in 5 bullet points:\n\n{input}"
                ),
                AiTool(
                    id = "story_plotter",
                    title = "Creative Story Plotter",
                    description = "Outlines fictional story arcs, plot twists, and character motives.",
                    category = "Writing & Content Creation",
                    promptTemplate = "Develop a compelling 3-act narrative plot line based on this concept: {input}"
                ),
                AiTool(
                    id = "tone_rewriter",
                    title = "Tone Adaptation Tool",
                    description = "Changes passage tone (Empathetic, Authoritative, Humorous, Urgent).",
                    category = "Writing & Content Creation",
                    promptTemplate = "Rewrite this text to adopt an authoritative yet empathetic tone:\n\n{input}"
                )
            )
        ),
        ToolCategory(
            id = "design",
            name = "Design & Vision Prompts",
            iconName = "Palette",
            description = "AI image prompts, UI design copy, microcopy, and branding",
            tools = listOf(
                AiTool(
                    id = "midjourney_prompt",
                    title = "Midjourney v6 Prompt Architect",
                    description = "Generates hyper-detailed Midjourney prompts with parameters.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Craft 3 hyper-detailed Midjourney v6 prompts with lighting, camera lens, aspect ratio (--ar 16:9), and style keywords for: {input}"
                ),
                AiTool(
                    id = "dalle_prompt",
                    title = "DALL-E 3 Precision Prompt Builder",
                    description = "Creates vivid, descriptive prompts optimized for OpenAI DALL-E.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Create a vivid, descriptive prompt for DALL-E 3 image generation capturing: {input}"
                ),
                AiTool(
                    id = "color_palette",
                    title = "Color Palette Generator",
                    description = "Generates HEX color codes with contrast scores for design themes.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Suggest a 5-color palette (Primary, Secondary, Accent, Neutral, Surface) with HEX codes and accessibility guidance for: {input}"
                ),
                AiTool(
                    id = "ux_microcopy",
                    title = "UX Microcopy & Button Labels",
                    description = "Writes onboarding, empty state, and CTA text for UI design.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Write UX microcopy (Button CTA, Success state, Error state, Tooltip) for: {input}"
                ),
                AiTool(
                    id = "svg_icon_helper",
                    title = "SVG Icon Concept Generator",
                    description = "Describes vector icon geometry and minimalist badge designs.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Describe the vector geometric layout, paths, and aesthetic for an icon representing: {input}"
                ),
                AiTool(
                    id = "ui_layout_spec",
                    title = "UI Screen Layout Specification",
                    description = "Outlines visual hierarchy, component breakdown, and wireframe specs.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Detail the UI design specification, grid hierarchy, and component layout for: {input}"
                ),
                AiTool(
                    id = "brand_naming",
                    title = "Brand & Product Naming Engine",
                    description = "Generates creative brand names with domain availability ideas.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Generate 15 catchy, memorable product or brand names for: {input}. Group by Modern, Minimalist, and Tech styles."
                ),
                AiTool(
                    id = "logo_concept",
                    title = "Logo Design Ideation",
                    description = "Provides visual concept directions for graphic logo creation.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Provide 3 visual logo design concepts (Abstract symbol, Monogram, Combination mark) for: {input}"
                ),
                AiTool(
                    id = "typography_pair",
                    title = "Typography Pairing Assistant",
                    description = "Pairs Google Fonts for headings, body text, and accents.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Recommend 3 Google Font pairing combinations (Heading + Body) that evoke the mood: {input}"
                ),
                AiTool(
                    id = "alt_text_gen",
                    title = "Accessibility Alt-Text Generator",
                    description = "Drafts compliant accessibility image descriptions.",
                    category = "Design & Vision Prompts",
                    promptTemplate = "Generate concise, descriptive accessibility alt-text for an image depicting: {input}"
                )
            )
        ),
        ToolCategory(
            id = "productivity",
            name = "Productivity & Business",
            iconName = "BusinessCenter",
            description = "Meetings, SWOT analyses, elevator pitches, and project specs",
            tools = listOf(
                AiTool(
                    id = "meeting_agenda",
                    title = "Agile Meeting Agenda Builder",
                    description = "Creates timed meeting agendas with discussion objectives.",
                    category = "Productivity & Business",
                    promptTemplate = "Build a structured meeting agenda with time allocations, key objectives, and action item templates for: {input}"
                ),
                AiTool(
                    id = "swot_analysis",
                    title = "SWOT Analysis Generator",
                    description = "Identifies Strengths, Weaknesses, Opportunities, and Threats.",
                    category = "Productivity & Business",
                    promptTemplate = "Perform a thorough SWOT analysis for this company or product strategy: {input}"
                ),
                AiTool(
                    id = "okr_planner",
                    title = "OKR & Key Results Framework",
                    description = "Drafts quarterly Objectives and measurable Key Results.",
                    category = "Productivity & Business",
                    promptTemplate = "Define 3 ambitious Objectives with 3 measurable Key Results (OKRs) for: {input}"
                ),
                AiTool(
                    id = "elevator_pitch",
                    title = "30-Second Elevator Pitch",
                    description = "Hooks investors or clients in under 100 words.",
                    category = "Productivity & Business",
                    promptTemplate = "Craft a compelling 30-second elevator pitch using problem-solution-impact structure for: {input}"
                ),
                AiTool(
                    id = "cover_letter",
                    title = "Tailored Cover Letter Writer",
                    description = "Aligns career background with target job requirements.",
                    category = "Productivity & Business",
                    promptTemplate = "Write a customized cover letter aligning applicant skills with this position or focus: {input}"
                ),
                AiTool(
                    id = "job_desc",
                    title = "Job Description Architect",
                    description = "Drafts modern tech job listings with responsibilities.",
                    category = "Productivity & Business",
                    promptTemplate = "Create a clear, attractive Job Description (Role Overview, Key Responsibilities, Requirements) for: {input}"
                ),
                AiTool(
                    id = "comp_analysis",
                    title = "Competitive Analysis Matrix",
                    description = "Compares market players on pricing, features, and positioning.",
                    category = "Productivity & Business",
                    promptTemplate = "Generate a competitive landscape review matrix comparing key competitors for: {input}"
                ),
                AiTool(
                    id = "invoice_itemizer",
                    title = "Statement of Work & Scope Draft",
                    description = "Outlines scope, deliverables, timeline, and pricing terms.",
                    category = "Productivity & Business",
                    promptTemplate = "Draft a formal Statement of Work (SOW) including scope boundaries, deliverables, and payment milestones for: {input}"
                ),
                AiTool(
                    id = "project_roadmap",
                    title = "Sprint & Roadmap Planner",
                    description = "Breaks product features into phased sprint milestones.",
                    category = "Productivity & Business",
                    promptTemplate = "Break down feature development into a 4-phase project roadmap for: {input}"
                ),
                AiTool(
                    id = "risk_matrix",
                    title = "Project Risk Assessment Matrix",
                    description = "Evaluates risk probability, severity, and mitigation plans.",
                    category = "Productivity & Business",
                    promptTemplate = "Identify operational, technical, and financial risks with mitigation strategies for: {input}"
                )
            )
        ),
        ToolCategory(
            id = "audio",
            name = "Audio & Voice Utilities",
            iconName = "Mic",
            description = "Scripts, podcast outlines, speech analysis, and voice scripts",
            tools = listOf(
                AiTool(
                    id = "voice_script",
                    title = "Voiceover Script Writer",
                    description = "Drafts timed audio scripts with tone cues and pause markers.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Write a 60-second voiceover script with audio cues [Pause], [Upbeat], and emphasis for: {input}"
                ),
                AiTool(
                    id = "podcast_intro",
                    title = "Podcast Episode Script & Hooks",
                    description = "Creates episode intro, interview questions, and sign-off.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Write a podcast episode script (Intro hook, sponsor segment, 5 core questions, Outro) for topic: {input}"
                ),
                AiTool(
                    id = "audio_summarizer",
                    title = "Transcript Cleaning & Summary",
                    description = "Removes filler words and formats audio transcriptions.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Clean filler words (ums, ahs), format, and summarize key dialogue points from this raw transcript:\n\n{input}"
                ),
                AiTool(
                    id = "speech_pacing",
                    title = "Speech Speed & Word Count Estimator",
                    description = "Calculates spoken duration and recommends pacing edits.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Analyze word count, estimate speaking time at 150wpm, and optimize pacing for:\n\n{input}"
                ),
                AiTool(
                    id = "lyric_assistant",
                    title = "Song Lyric & Rhyme Assistant",
                    description = "Generates song verses, choruses, and rhyming schemes.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Write song lyrics (Verse, Chorus, Bridge) in rhythm and rhyme scheme for concept: {input}"
                ),
                AiTool(
                    id = "sfx_prompt",
                    title = "Sound Effect (SFX) Prompt Builder",
                    description = "Generates sound design prompts for ElevenLabs or audio tools.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Describe detailed audio texture, frequency range, and spatial effects for sound design prompt: {input}"
                ),
                AiTool(
                    id = "voice_tone_analyzer",
                    title = "Voice Speech Sentiment Analyzer",
                    description = "Evaluates confidence, clarity, and tone in spoken transcripts.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Analyze the tone, confidence, clarity, and emotional resonance in this speech excerpt:\n\n{input}"
                ),
                AiTool(
                    id = "pronounce_guide",
                    title = "Phonetic Pronunciation Guide",
                    description = "Provides IPA and phonetic spellings for complex names or terms.",
                    category = "Audio & Voice Utilities",
                    promptTemplate = "Provide standard IPA and phonetic respelling pronunciation guides for: {input}"
                )
            )
        ),
        ToolCategory(
            id = "learning",
            name = "Learning & Study",
            iconName = "School",
            description = "Flashcards, concept breakdowns, quizzes, and study schedules",
            tools = listOf(
                AiTool(
                    id = "flashcard_gen",
                    title = "Anki Flashcard Generator",
                    description = "Creates Question-Answer flashcard pairs for spaced repetition.",
                    category = "Learning & Study",
                    promptTemplate = "Generate 8 flashcard pairs (Front Question / Back Answer) covering key concepts in: {input}"
                ),
                AiTool(
                    id = "feynman_explainer",
                    title = "Feynman Technique Explainer",
                    description = "Explains complex topics using simple analogies for 10-year-olds.",
                    category = "Learning & Study",
                    promptTemplate = "Explain the following concept using simple analogies, zero jargon, and clear steps:\n\n{input}"
                ),
                AiTool(
                    id = "quiz_builder",
                    title = "Multiple Choice Quiz Generator",
                    description = "Drafts test questions with answer keys and explanations.",
                    category = "Learning & Study",
                    promptTemplate = "Create a 5-question multiple choice quiz with answer keys and explanations on: {input}"
                ),
                AiTool(
                    id = "study_planner",
                    title = "Exam Prep Schedule Maker",
                    description = "Breaks course syllabus into a day-by-day study calendar.",
                    category = "Learning & Study",
                    promptTemplate = "Create a 7-day revision study schedule with daily goals and review breaks for: {input}"
                ),
                AiTool(
                    id = "math_solver",
                    title = "Math Problem Step-by-Step Solver",
                    description = "Solves equations and explains mathematical logic step-by-step.",
                    category = "Learning & Study",
                    promptTemplate = "Solve this math problem step-by-step showing formulas, algebra substitutions, and final result:\n\n{input}"
                ),
                AiTool(
                    id = "book_summarizer",
                    title = "Deep Book Chapter Summary",
                    description = "Summarizes key ideas, quotes, and lessons from books.",
                    category = "Learning & Study",
                    promptTemplate = "Provide a deep summary of major takeaways, core arguments, and quotes for book or topic: {input}"
                ),
                AiTool(
                    id = "mnemonic_gen",
                    title = "Mnemonic Device Creator",
                    description = "Creates acronyms and visual memory hooks for lists.",
                    category = "Learning & Study",
                    promptTemplate = "Create memorable acronyms, rhymes, or visual association mnemonics to memorize: {input}"
                ),
                AiTool(
                    id = "lang_translator",
                    title = "Nuanced Language Translator",
                    description = "Translates text with cultural context and idiom notes.",
                    category = "Learning & Study",
                    promptTemplate = "Translate the following text accurately with cultural nuance notes and literal breakdown:\n\n{input}"
                )
            )
        ),
        ToolCategory(
            id = "utilities",
            name = "Utilities & Data",
            iconName = "Build",
            description = "CSV conversion, password check, cron expressions, markdown tables",
            tools = listOf(
                AiTool(
                    id = "csv_parser",
                    title = "CSV to JSON / Markdown Converter",
                    description = "Transforms unstructured text or tables into clean JSON.",
                    category = "Utilities & Data",
                    promptTemplate = "Parse and convert the following raw table/data into formatted JSON and Markdown Table:\n\n{input}"
                ),
                AiTool(
                    id = "regex_validator",
                    title = "Regex Tester & Debugger",
                    description = "Tests regex against sample inputs and highlights errors.",
                    category = "Utilities & Data",
                    promptTemplate = "Analyze why this regex or string input fails or passes, and fix pattern errors:\n\n{input}"
                ),
                AiTool(
                    id = "password_eval",
                    title = "Password Security Evaluator",
                    description = "Analyzes entropy, pattern predictability, and brute-force time.",
                    category = "Utilities & Data",
                    promptTemplate = "Evaluate entropy and vulnerability of password rules or string structures (do not leak keys):\n\n{input}"
                ),
                AiTool(
                    id = "cron_helper",
                    title = "Cron Expression Explainer & Builder",
                    description = "Translates cron schedules into human text and vice versa.",
                    category = "Utilities & Data",
                    promptTemplate = "Explain or generate a 5-part Cron expression for execution schedule: {input}"
                ),
                AiTool(
                    id = "md_table",
                    title = "Markdown Table Formatter",
                    description = "Aligns text into clean Markdown data tables.",
                    category = "Utilities & Data",
                    promptTemplate = "Format the following data into a clean, aligned Markdown table:\n\n{input}"
                ),
                AiTool(
                    id = "unit_converter",
                    title = "Unit & Metric Calculation Assistant",
                    description = "Converts complex units (thermal, data, fluid, currency).",
                    category = "Utilities & Data",
                    promptTemplate = "Perform unit conversion with exact formulas and step calculations for: {input}"
                ),
                AiTool(
                    id = "text_stats",
                    title = "Text Analyzer & Readability Metric",
                    description = "Measures word count, character count, and Flesch-Kincaid score.",
                    category = "Utilities & Data",
                    promptTemplate = "Calculate word count, reading time, sentiment, and reading difficulty score for:\n\n{input}"
                ),
                AiTool(
                    id = "diff_checker",
                    title = "Text & Logic Diff Comparison",
                    description = "Compares two text blocks or specs and highlights differences.",
                    category = "Utilities & Data",
                    promptTemplate = "Compare these two text versions and list additions, deletions, and semantic changes:\n\n{input}"
                )
            )
        ),
        ToolCategory(
            id = "agents",
            name = "AI Agents & Automation",
            iconName = "SmartToy",
            description = "Prompt chains, task decomposition, agent planning, fact checking",
            tools = listOf(
                AiTool(
                    id = "prompt_chain",
                    title = "Autonomous Prompt Chain Planner",
                    description = "Breaks complex goals into sequential LLM prompt steps.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Design a 5-step sequential AI prompt pipeline (Inputs, System Prompts, Outputs) to accomplish goal: {input}"
                ),
                AiTool(
                    id = "search_synth",
                    title = "Web Research Synthesizer",
                    description = "Synthesizes multi-source research into structured briefs.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Synthesize market or technical topic research into a structured synthesis report on: {input}"
                ),
                AiTool(
                    id = "task_breakdown",
                    title = "Sub-Task Decomposition Agent",
                    description = "Decomposes high-level goals into estimated task tickets.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Decompose this high-level milestone into sub-tasks with estimated story points and dependencies:\n\n{input}"
                ),
                AiTool(
                    id = "support_bot",
                    title = "Customer Support Bot Response",
                    description = "Drafts empathetic support resolutions using FAQ guidelines.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Draft a professional customer support response addressing this user complaint or inquiry:\n\n{input}"
                ),
                AiTool(
                    id = "code_reviewer",
                    title = "Automated Code Review Agent",
                    description = "Performs automated PR security and code quality reviews.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Act as a Senior Principal Engineer and perform a Pull Request review for:\n\n{input}"
                ),
                AiTool(
                    id = "market_researcher",
                    title = "Market Intelligence Agent",
                    description = "Analyzes TAM/SAM, consumer demographics, and trends.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Prepare a Market Research Brief (Market Size, Key Trends, Target Demographics, Barriers to Entry) for: {input}"
                ),
                AiTool(
                    id = "fact_checker",
                    title = "Fact-Checking & Source Audit",
                    description = "Cross-examines claims and identifies unverified statements.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Audit claims in this text, identifying facts, assumptions, and statements requiring source verification:\n\n{input}"
                ),
                AiTool(
                    id = "data_extractor",
                    title = "Entities & Structured Data Extractor",
                    description = "Extracts names, dates, amounts, and locations from text.",
                    category = "AI Agents & Automation",
                    promptTemplate = "Extract key entities (People, Organizations, Dates, Monetary Values, Locations) into JSON from:\n\n{input}"
                )
            )
        ),
        ToolCategory(
            id = "math",
            name = "Math & Logic",
            iconName = "Functions",
            description = "Calculators, truth tables, financial formulas, and logic analysis",
            tools = listOf(
                AiTool(
                    id = "equation_solver",
                    title = "Algebraic & Calculus Solver",
                    description = "Solves linear, quadratic, and differential equations.",
                    category = "Math & Logic",
                    promptTemplate = "Solve the following mathematical equation showing exact steps and graph properties: {input}"
                ),
                AiTool(
                    id = "matrix_calc",
                    title = "Matrix Transformation Assistant",
                    description = "Calculates determinants, eigenvalues, and matrix products.",
                    category = "Math & Logic",
                    promptTemplate = "Compute matrix calculations (Determinant, Inverse, Eigenvalues) for matrix input: {input}"
                ),
                AiTool(
                    id = "logic_truth_table",
                    title = "Boolean Truth Table Generator",
                    description = "Generates truth tables for propositional logic statements.",
                    category = "Math & Logic",
                    promptTemplate = "Build a complete Truth Table and simplify Boolean expression: {input}"
                ),
                AiTool(
                    id = "prob_helper",
                    title = "Probability & Bayes Solver",
                    description = "Solves combinatorics, permutations, and Bayesian problems.",
                    category = "Math & Logic",
                    promptTemplate = "Calculate exact probability step-by-step using formulas for problem: {input}"
                ),
                AiTool(
                    id = "fin_interest",
                    title = "Compound Interest & Loan Calc",
                    description = "Models ROI, amortization schedules, and compound growth.",
                    category = "Math & Logic",
                    promptTemplate = "Calculate compound growth, breakdown monthly payments, and total interest for financial inputs: {input}"
                ),
                AiTool(
                    id = "stats_calc",
                    title = "Statistical Distribution Helper",
                    description = "Computes mean, median, variance, std dev, and z-scores.",
                    category = "Math & Logic",
                    promptTemplate = "Calculate statistical summary metrics (Mean, Median, Mode, Variance, Standard Deviation, Outliers) for: {input}"
                ),
                AiTool(
                    id = "geom_formulas",
                    title = "Geometry & Trigonometry Solver",
                    description = "Calculates surface areas, volumes, and sine/cosine values.",
                    category = "Math & Logic",
                    promptTemplate = "Solve geometry / trigonometry measurements, angles, and volumes for: {input}"
                ),
                AiTool(
                    id = "sequence_analyzer",
                    title = "Number Sequence & Series Analyzer",
                    description = "Identifies Fibonacci, arithmetic, and geometric series formulas.",
                    category = "Math & Logic",
                    promptTemplate = "Analyze the sequence, identify the pattern formula, and compute the next 5 terms for: {input}"
                )
            )
        )
    )

    val totalToolCount: Int get() = categories.sumOf { it.tools.size }
}
