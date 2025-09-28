-- Lua脚本 原子性增加key的值

local key = KEYS[1]
local expire_time = ARGV[1]

local current = redis.call("INCR", key)

if current == 1 then
    redis.call("EXPIRE", key, expire_time)
end

return current