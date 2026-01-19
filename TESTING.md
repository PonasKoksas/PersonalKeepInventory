# PersonalKeepInventory - Testing Guide

Complete testing procedures to verify the plugin works correctly.

## Pre-Testing Checklist

- [ ] Plugin is installed in `/plugins/` folder
- [ ] Server has been restarted
- [ ] You have OP permissions
- [ ] You have at least one other player to test with (or use two accounts)

## Test Suite

### Test 1: Plugin Loading ✅

**Objective:** Verify the plugin loads correctly

**Steps:**
1. Check server startup logs:
   ```bash
   tail -100 /opt/minecraft/logs/latest.log | grep PersonalKeepInventory
   ```

**Expected Output:**
```
[Server] [PersonalKeepInventory] PersonalKeepInventory has been enabled!
[Server] [PersonalKeepInventory] Loaded 0 players with keep inventory enabled
```

**Pass Criteria:** No errors, plugin loads successfully

---

### Test 2: Help Command ✅

**Objective:** Verify command registration

**In-game command:**
```
/pki help
```

**Expected Output:**
```
===== PersonalKeepInventory Help =====
/pki enable <player> - Enable keep inventory for a player
/pki disable <player> - Disable keep inventory for a player
/pki toggle <player> - Toggle keep inventory for a player
/pki check <player> - Check player's keep inventory status
/pki list - List all players with keep inventory
/pki reload - Reload configuration
/pki help - Show this help message
Aliases: /pki or /personalkeepinventory
```

**Pass Criteria:** Help menu displays correctly

---

### Test 3: Enable Keep Inventory ✅

**Objective:** Enable keep inventory for a player

**In-game command:**
```
/pki enable <TestPlayer>
```

**Expected Output:**
```
Enabled keep inventory for TestPlayer
```

**Player should receive:**
```
Keep inventory has been enabled for you!
```

**Pass Criteria:** 
- Success message displayed
- Player receives notification
- No errors in console

---

### Test 4: Check Status ✅

**Objective:** Verify status checking works

**In-game command:**
```
/pki check <TestPlayer>
```

**Expected Output:**
```
TestPlayer has keep inventory ENABLED
```

**Pass Criteria:** Status is correctly reported as ENABLED

---

### Test 5: Death Test - Keep Inventory Working ✅

**Objective:** Verify items are kept on death

**Setup:**
1. Enable keep inventory for test player
2. Give player some items
3. Note player's experience level

**Test:**
1. Player kills themselves (fall damage, lava, etc.)
2. Check if items are still in inventory
3. Check if experience level is retained

**Expected Behavior:**
- ✅ All items remain in inventory
- ✅ Experience level unchanged
- ✅ No items dropped on ground
- ✅ Message: "Your items were kept due to personal keep inventory!"

**Pass Criteria:** Player keeps everything on death

---

### Test 6: List Command ✅

**Objective:** Verify list displays enabled players

**In-game command:**
```
/pki list
```

**Expected Output:**
```
Players with keep inventory enabled:
  - TestPlayer (online)
Total: 1 players
```

**Pass Criteria:** Test player appears in list

---

### Test 7: Disable Keep Inventory ✅

**Objective:** Disable keep inventory for a player

**In-game command:**
```
/pki disable <TestPlayer>
```

**Expected Output:**
```
Disabled keep inventory for TestPlayer
```

**Player should receive:**
```
Keep inventory has been disabled for you!
```

**Pass Criteria:**
- Success message displayed
- Player receives notification

---

### Test 8: Death Test - Normal Behavior ✅

**Objective:** Verify items are dropped when disabled

**Setup:**
1. Ensure keep inventory is disabled for test player
2. Give player some items
3. Note player's experience level

**Test:**
1. Player kills themselves
2. Check if items dropped on ground
3. Check if experience was lost

**Expected Behavior:**
- ✅ Items drop on ground
- ✅ Experience is lost
- ✅ No "kept items" message

**Pass Criteria:** Normal Minecraft death behavior occurs

---

### Test 9: Toggle Command ✅

**Objective:** Verify toggle switches state correctly

**In-game commands:**
```
/pki toggle <TestPlayer>
/pki check <TestPlayer>
/pki toggle <TestPlayer>
/pki check <TestPlayer>
```

**Expected Output:**
```
Enabled keep inventory for TestPlayer
TestPlayer has keep inventory ENABLED
Disabled keep inventory for TestPlayer
TestPlayer has keep inventory DISABLED
```

**Pass Criteria:** Toggle switches between states correctly

---

### Test 10: Persistence Test ✅

**Objective:** Verify settings persist across server restart

**Steps:**
1. Enable keep inventory for a player
   ```
   /pki enable <TestPlayer>
   ```
2. Check status
   ```
   /pki check <TestPlayer>
   ```
   Output: `TestPlayer has keep inventory ENABLED`

3. **Restart the server**
   ```bash
   sudo systemctl restart minecraft
   ```

4. After restart, check status again
   ```
   /pki check <TestPlayer>
   ```

**Expected Output:**
```
TestPlayer has keep inventory ENABLED
```

**Pass Criteria:** Setting persists after restart

---

### Test 11: Offline Player Test ✅

**Objective:** Verify plugin handles offline players

**Steps:**
1. Enable keep inventory for an offline player (use UUID if needed)
2. Player logs in
3. Player dies

**Expected Behavior:**
- Setting is remembered when player logs in
- Items are kept on death

**Pass Criteria:** Works for offline players

---

### Test 12: Multiple Players Test ✅

**Objective:** Verify multiple players can be managed independently

**Steps:**
1. Enable for Player A: `/pki enable PlayerA`
2. Don't enable for Player B
3. Both players die
4. Check results

**Expected Behavior:**
- Player A keeps inventory
- Player B loses inventory (normal Minecraft)

**Pass Criteria:** Settings are independent per player

---

### Test 13: Reload Command ✅

**Objective:** Verify configuration reload works

**Steps:**
1. Edit config file (change notify-on-death to false)
2. Run: `/pki reload`
3. Test if notification appears on death

**Expected Behavior:**
- Config reloads without restart
- Changes take effect immediately

**Pass Criteria:** No errors, config reloaded

---

### Test 14: Permission Test ✅

**Objective:** Verify non-OP players cannot use commands

**Steps:**
1. Remove OP from a player: `/deop TestPlayer`
2. Player tries: `/pki enable SomePlayer`

**Expected Output:**
```
You don't have permission to use this command!
```

**Pass Criteria:** Non-OP players are blocked

---

### Test 15: Global Gamerule Independence ✅

**Objective:** Verify plugin works independently of gamerule

**Setup:**
1. Set global gamerule OFF: `/gamerule keepInventory false`
2. Enable for one player: `/pki enable TestPlayer`
3. Leave another player without it

**Test:**
- Player with personal keep inventory dies → Keeps items ✅
- Player without personal keep inventory dies → Loses items ✅

**Pass Criteria:** Plugin works independently of global gamerule

---

## Integration Tests

### Integration Test 1: With Backups ✅

**Objective:** Verify plugin data is backed up

**Steps:**
1. Enable keep inventory for several players
2. Wait for automatic backup (3 AM) or trigger manually
3. Check backup includes plugin data

**Files to verify in backup:**
- `plugins/PersonalKeepInventory-1.0.0.jar`
- `plugins/PersonalKeepInventory/config.yml`
- `plugins/PersonalKeepInventory/players.yml`

**Pass Criteria:** Plugin data included in VM backup

---

### Integration Test 2: With Other Plugins ✅

**Objective:** Verify compatibility with other plugins

**Test:** Run with other common plugins active

**Pass Criteria:** No conflicts, all plugins work

---

## Performance Tests

### Performance Test 1: Death Event Performance ✅

**Objective:** Ensure no lag on player death

**Test:**
1. Enable for 10+ players
2. Multiple players die simultaneously
3. Monitor server TPS

**Expected:** No TPS drop, instant processing

**Pass Criteria:** No performance impact

---

## Stress Tests

### Stress Test 1: Large Player List ✅

**Objective:** Test with many players

**Setup:**
1. Enable for 50+ players (can use UUIDs)
2. Restart server
3. Check load time

**Pass Criteria:** Loads quickly, no errors

---

## Test Results Template

Copy this template for your testing:

```
=== PersonalKeepInventory Test Results ===

Date: ____________________
Tester: ____________________
Server Version: ____________________
Plugin Version: 1.0.0

Basic Tests:
[ ] Test 1: Plugin Loading
[ ] Test 2: Help Command
[ ] Test 3: Enable Keep Inventory
[ ] Test 4: Check Status
[ ] Test 5: Death Test - Keep Working
[ ] Test 6: List Command
[ ] Test 7: Disable Keep Inventory
[ ] Test 8: Death Test - Normal Behavior
[ ] Test 9: Toggle Command
[ ] Test 10: Persistence Test
[ ] Test 11: Offline Player Test
[ ] Test 12: Multiple Players Test
[ ] Test 13: Reload Command
[ ] Test 14: Permission Test
[ ] Test 15: Global Gamerule Independence

Integration Tests:
[ ] Integration Test 1: With Backups
[ ] Integration Test 2: With Other Plugins

Performance Tests:
[ ] Performance Test 1: Death Event Performance

Stress Tests:
[ ] Stress Test 1: Large Player List

Issues Found:
_________________________________________________
_________________________________________________
_________________________________________________

Overall Status: [ ] PASS [ ] FAIL
Notes:
_________________________________________________
_________________________________________________
```

---

## Troubleshooting Failed Tests

### If Test 5 Fails (Items Not Kept)
1. Check player is actually in the list: `/pki list`
2. Verify no errors in console
3. Try `/pki reload` and test again
4. Check `players.yml` file has correct UUID

### If Test 10 Fails (Persistence)
1. Check `plugins/PersonalKeepInventory/players.yml` exists
2. Verify file has write permissions
3. Check server logs for save errors

### If Test 13 Fails (Reload)
1. Check config.yml syntax (valid YAML)
2. Look for errors in console
3. Try full server restart instead

---

## Continuous Testing

**After each update:**
1. Run Tests 1-9 (basic functionality)
2. Run Test 10 (persistence)
3. Spot-check one integration test

**Before production deployment:**
1. Run full test suite
2. Test with actual players
3. Monitor for 24 hours

**Monthly maintenance:**
1. Verify Test 10 (persistence)
2. Check backup integration
3. Review logs for any warnings

---

## Sign-Off

After successful testing:

```
✅ All tests passed
✅ No critical issues found
✅ Plugin approved for production use

Signed: ____________________
Date: ____________________
```

Happy testing! 🧪
