package p130fe;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fe.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5181u {
    /* JADX INFO: renamed from: a */
    public abstract AbstractC5181u mo24105a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC5181u mo24106b(Map map);

    /* JADX INFO: renamed from: c */
    public abstract AbstractC5182v mo24107c();

    /* JADX INFO: renamed from: d */
    public abstract Map mo24108d();

    /* JADX INFO: renamed from: e */
    public final AbstractC5182v m24117e() {
        mo24106b(Collections.unmodifiableMap(mo24108d()));
        return mo24107c();
    }
}
