package p130fe;

import java.util.Map;

/* JADX INFO: renamed from: fe.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5163c extends AbstractC5181u {

    /* JADX INFO: renamed from: a */
    public Integer f20495a;

    /* JADX INFO: renamed from: b */
    public Map f20496b;

    @Override // p130fe.AbstractC5181u
    /* JADX INFO: renamed from: a */
    public final AbstractC5181u mo24105a(int i10) {
        this.f20495a = Integer.valueOf(i10);
        return this;
    }

    @Override // p130fe.AbstractC5181u
    /* JADX INFO: renamed from: b */
    public final AbstractC5181u mo24106b(Map map) {
        if (map == null) {
            throw new NullPointerException("Null splitInstallErrorCodeByModule");
        }
        this.f20496b = map;
        return this;
    }

    @Override // p130fe.AbstractC5181u
    /* JADX INFO: renamed from: c */
    public final AbstractC5182v mo24107c() {
        if (this.f20496b != null) {
            return new C5166f(this.f20495a, this.f20496b, null);
        }
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }

    @Override // p130fe.AbstractC5181u
    /* JADX INFO: renamed from: d */
    public final Map mo24108d() {
        Map map = this.f20496b;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
