package backtraceio.library.models.metrics;

import java.util.HashMap;
import java.util.Map;
import mg.InterfaceC8061c;

/* JADX INFO: loaded from: classes.dex */
public abstract class Event {

    @InterfaceC8061c("attributes")
    protected Map<String, String> attributes = new HashMap();

    @InterfaceC8061c("timestamp")
    protected long timestamp;

    public Event(long j10) {
        this.timestamp = j10;
    }

    public void addAttributesImpl(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.attributes.putAll(map);
    }

    public Map<String, String> getAttributes() {
        return this.attributes;
    }

    public abstract String getName();

    public long getTimestamp() {
        return this.timestamp;
    }
}
