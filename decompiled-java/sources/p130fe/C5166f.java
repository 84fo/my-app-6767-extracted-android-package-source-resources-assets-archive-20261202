package p130fe;

import java.util.Map;

/* JADX INFO: renamed from: fe.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5166f extends AbstractC5182v {

    /* JADX INFO: renamed from: b */
    public final Integer f20500b;

    /* JADX INFO: renamed from: c */
    public final Map f20501c;

    public /* synthetic */ C5166f(Integer num, Map map, C5165e c5165e) {
        this.f20500b = num;
        this.f20501c = map;
    }

    @Override // p130fe.AbstractC5182v
    /* JADX INFO: renamed from: a */
    public final Integer mo24114a() {
        return this.f20500b;
    }

    @Override // p130fe.AbstractC5182v
    /* JADX INFO: renamed from: b */
    public final Map mo24115b() {
        return this.f20501c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5182v) {
            AbstractC5182v abstractC5182v = (AbstractC5182v) obj;
            Integer num = this.f20500b;
            if (num != null ? num.equals(abstractC5182v.mo24114a()) : abstractC5182v.mo24114a() == null) {
                if (this.f20501c.equals(abstractC5182v.mo24115b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f20500b;
        return (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f20501c.hashCode();
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.f20500b + ", splitInstallErrorCodeByModule=" + String.valueOf(this.f20501c) + "}";
    }
}
