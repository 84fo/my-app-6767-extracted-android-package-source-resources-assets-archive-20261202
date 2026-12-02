package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m1 */
/* JADX INFO: loaded from: classes.dex */
public class C0630m1 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final List<String> f2641a;

    public C0630m1(InterfaceC0644r0 interfaceC0644r0) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f2641a = null;
    }

    /* JADX INFO: renamed from: a */
    public C0593a0 m3124a() {
        return new C0593a0(getMessage());
    }
}
