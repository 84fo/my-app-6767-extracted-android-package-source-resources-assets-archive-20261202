package p070d8;

import android.content.Context;
import androidx.annotation.NonNull;
import p290m8.InterfaceC7899a;

/* JADX INFO: renamed from: d8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3589c extends AbstractC3594h {

    /* JADX INFO: renamed from: a */
    public final Context f15570a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7899a f15571b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7899a f15572c;

    /* JADX INFO: renamed from: d */
    public final String f15573d;

    public C3589c(Context context, InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f15570a = context;
        if (interfaceC7899a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f15571b = interfaceC7899a;
        if (interfaceC7899a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f15572c = interfaceC7899a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f15573d = str;
    }

    @Override // p070d8.AbstractC3594h
    /* JADX INFO: renamed from: b */
    public Context mo19080b() {
        return this.f15570a;
    }

    @Override // p070d8.AbstractC3594h
    @NonNull
    /* JADX INFO: renamed from: c */
    public String mo19081c() {
        return this.f15573d;
    }

    @Override // p070d8.AbstractC3594h
    /* JADX INFO: renamed from: d */
    public InterfaceC7899a mo19082d() {
        return this.f15572c;
    }

    @Override // p070d8.AbstractC3594h
    /* JADX INFO: renamed from: e */
    public InterfaceC7899a mo19083e() {
        return this.f15571b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3594h) {
            AbstractC3594h abstractC3594h = (AbstractC3594h) obj;
            if (this.f15570a.equals(abstractC3594h.mo19080b()) && this.f15571b.equals(abstractC3594h.mo19083e()) && this.f15572c.equals(abstractC3594h.mo19082d()) && this.f15573d.equals(abstractC3594h.mo19081c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f15570a.hashCode() ^ 1000003) * 1000003) ^ this.f15571b.hashCode()) * 1000003) ^ this.f15572c.hashCode()) * 1000003) ^ this.f15573d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f15570a + ", wallClock=" + this.f15571b + ", monotonicClock=" + this.f15572c + ", backendName=" + this.f15573d + "}";
    }
}
