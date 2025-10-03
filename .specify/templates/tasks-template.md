# Tasks: [FEATURE NAME]

**Input**: Design documents from `/specs/[###-feature-name]/`
**Prerequisites**: plan.md (required), research.md, data-model.md, contracts/

## Execution Flow (main)
```
1. Load plan.md from feature directory
   → If not found: ERROR "No implementation plan found"
   → Extract: tech stack, libraries, structure
2. Load optional design documents:
   → data-model.md: Extract entities → model tasks
   → contracts/: Each file → contract test task
   → research.md: Extract decisions → setup tasks
3. Generate tasks by category:
   → Setup: project init, dependencies, linting
   → Tests: contract tests, integration tests
   → Core: models, services, CLI commands
   → Integration: DB, middleware, logging
   → Polish: unit tests, performance, docs
4. Apply task rules:
   → Different files = mark [P] for parallel
   → Same file = sequential (no [P])
   → Tests before implementation (TDD)
5. Number tasks sequentially (T001, T002...)
6. Generate dependency graph
7. Create parallel execution examples
8. Validate task completeness:
   → All contracts have tests?
   → All entities have models?
   → All endpoints implemented?
9. Return: SUCCESS (tasks ready for execution)
```

## Format: `[ID] [P?] Description`
- **[P]**: Can run in parallel (different files, no dependencies)
- Include exact file paths in descriptions

## Path Conventions
- **Single project**: `src/`, `tests/` at repository root
- **Web app**: `backend/src/`, `frontend/src/`
- **Mobile**: `api/src/`, `ios/src/` or `android/src/`
- Paths shown below assume single project - adjust based on plan.md structure

## Phase 3.1: Setup
- [ ] T001 Create project structure per implementation plan
- [ ] T002 Initialize [language] project with [framework] dependencies  
- [ ] T003 [P] Configure linting and formatting tools
- [ ] T004 [P] Configure security scanning and dependency audit tools
- [ ] T005 [P] Set up encryption libraries for data persistence
- [ ] T006 [P] Configure async/await patterns and background task handling

## Phase 3.2: Tests First (TDD) ⚠️ MUST COMPLETE BEFORE 3.3
**CRITICAL: These tests MUST be written and MUST FAIL before ANY implementation**
- [ ] T007 [P] Security test for credential handling in tests/security/test_credentials.py
- [ ] T008 [P] Security test for data encryption in tests/security/test_encryption.py
- [ ] T009 [P] Async operation test in tests/integration/test_async_operations.py
- [ ] T010 [P] UI navigation flow test in tests/ui/test_navigation.py
- [ ] T011 [P] Data persistence test in tests/integration/test_data_storage.py

## Phase 3.3: Core Implementation (ONLY after tests are failing)
- [ ] T012 [P] Authentication service with secure credential handling
- [ ] T013 [P] Data encryption/decryption service
- [ ] T014 [P] Async data fetching service
- [ ] T015 Configuration screen UI with input validation
- [ ] T016 Main screen UI with status updates
- [ ] T017 Navigation between screens
- [ ] T018 Error handling and user feedback

## Phase 3.4: Integration
- [ ] T019 Connect authentication to secure storage
- [ ] T020 Integrate async operations with UI progress indicators
- [ ] T021 Wire up configuration persistence
- [ ] T022 Connect scanning service to data fetching
- [ ] T023 Security audit and validation

## Phase 3.5: Polish
- [ ] T024 [P] Unit tests for calculation accuracy
- [ ] T025 [P] Performance tests for async operations
- [ ] T026 [P] Mobile UI responsiveness testing
- [ ] T027 Security penetration testing
- [ ] T028 User experience validation

## Dependencies
- Tests (T004-T007) before implementation (T008-T014)
- T008 blocks T009, T015
- T016 blocks T018
- Implementation before polish (T019-T023)

## Parallel Example
```
# Launch T004-T007 together:
Task: "Contract test POST /api/users in tests/contract/test_users_post.py"
Task: "Contract test GET /api/users/{id} in tests/contract/test_users_get.py"
Task: "Integration test registration in tests/integration/test_registration.py"
Task: "Integration test auth in tests/integration/test_auth.py"
```

## Notes
- [P] tasks = different files, no dependencies
- Verify tests fail before implementing
- Commit after each task
- Avoid: vague tasks, same file conflicts

## Task Generation Rules
*Applied during main() execution*

1. **From Contracts**:
   - Each contract file → contract test task [P]
   - Each endpoint → implementation task
   
2. **From Data Model**:
   - Each entity → model creation task [P]
   - Relationships → service layer tasks
   
3. **From User Stories**:
   - Each story → integration test [P]
   - Quickstart scenarios → validation tasks

4. **Ordering**:
   - Setup → Tests → Models → Services → Endpoints → Polish
   - Dependencies block parallel execution

## Validation Checklist
*GATE: Checked by main() before returning*

- [ ] All contracts have corresponding tests
- [ ] All entities have model tasks
- [ ] All tests come before implementation
- [ ] Parallel tasks truly independent
- [ ] Each task specifies exact file path
- [ ] No task modifies same file as another [P] task