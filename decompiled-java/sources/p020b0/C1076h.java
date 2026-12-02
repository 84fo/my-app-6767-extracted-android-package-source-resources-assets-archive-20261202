package p020b0;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: renamed from: b0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1076h {

    /* JADX INFO: renamed from: a */
    public final c f4472a;

    /* JADX INFO: renamed from: b0.h$a */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        public final InputConfiguration f4473a;

        public a(Object obj) {
            this.f4473a = (InputConfiguration) obj;
        }

        @Override // p020b0.C1076h.c
        /* JADX INFO: renamed from: a */
        public Object mo6007a() {
            return this.f4473a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f4473a, ((c) obj).mo6007a());
            }
            return false;
        }

        public int hashCode() {
            return this.f4473a.hashCode();
        }

        public String toString() {
            return this.f4473a.toString();
        }
    }

    /* JADX INFO: renamed from: b0.h$b */
    public static final class b extends a {
        public b(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: renamed from: b0.h$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        Object mo6007a();
    }

    public C1076h(c cVar) {
        this.f4472a = cVar;
    }

    /* JADX INFO: renamed from: b */
    public static C1076h m6005b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new C1076h(new b(obj)) : new C1076h(new a(obj));
    }

    /* JADX INFO: renamed from: a */
    public Object m6006a() {
        return this.f4472a.mo6007a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1076h) {
            return this.f4472a.equals(((C1076h) obj).f4472a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4472a.hashCode();
    }

    public String toString() {
        return this.f4472a.toString();
    }
}
