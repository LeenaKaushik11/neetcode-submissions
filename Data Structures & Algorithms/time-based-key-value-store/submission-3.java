class TimeMap {
    class val {
        String value;
        int timestamp;
        val(String v, int t) {
            value = v;
            timestamp = t;
        }
    }
    Map<String, List<val>> hm;
    public TimeMap() {
        hm = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        hm.putIfAbsent(key, new ArrayList<>());
        hm.get(key).add(new val(value, timestamp));
    }

    public String get(String key, int timestamp) {
        if (hm.get(key) == null)
            return "";
        List<val> v = hm.get(key);
        int l = 0;
        int r = v.size() - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            //System.out.println("mid "+mid);
            if (v.get(mid).timestamp == timestamp)
                return v.get(mid).value;
            if (v.get(mid).timestamp < timestamp)
                l = mid + 1;
            else
                r = mid - 1;
        }
        //System.out.println("hello");
        return r < 0 ? "" : v.get(r).value;
    }
}
