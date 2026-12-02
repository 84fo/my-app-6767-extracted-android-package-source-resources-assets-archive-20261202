package p213j8;

import java.util.Map;
import p290m8.InterfaceC7899a;
import p615z7.EnumC13747e;

/* JADX INFO: renamed from: j8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6753b extends AbstractC6757f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7899a f26105a;

    /* JADX INFO: renamed from: b */
    public final Map<EnumC13747e, AbstractC6757f.b> f26106b;

    public C6753b(InterfaceC7899a interfaceC7899a, Map<EnumC13747e, AbstractC6757f.b> map) {
        if (interfaceC7899a == null) {
            throw new NullPointerException("Null clock");
        }
        this.f26105a = interfaceC7899a;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f26106b = map;
    }

    @Override // p213j8.AbstractC6757f
    /* JADX INFO: renamed from: e */
    public InterfaceC7899a mo28669e() {
        return this.f26105a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6757f) {
            AbstractC6757f abstractC6757f = (AbstractC6757f) obj;
            if (this.f26105a.equals(abstractC6757f.mo28669e()) && this.f26106b.equals(abstractC6757f.mo28670h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p213j8.AbstractC6757f
    /* JADX INFO: renamed from: h */
    public Map<EnumC13747e, AbstractC6757f.b> mo28670h() {
        return this.f26106b;
    }

    public int hashCode() {
        return ((this.f26105a.hashCode() ^ 1000003) * 1000003) ^ this.f26106b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f26105a + ", values=" + this.f26106b + "}";
    }
}
