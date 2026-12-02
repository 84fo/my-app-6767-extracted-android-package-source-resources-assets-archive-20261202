package lt;

import androidx.annotation.NonNull;
import mt.C8383c;
import p399qt.AbstractC10547a;
import p430rt.C10824b;
import p430rt.InterfaceC10823a;
import pt.AbstractC10107a;
import pt.AbstractC10110d;
import pt.C10111e;

/* JADX INFO: renamed from: lt.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7696g {

    /* JADX INFO: renamed from: a */
    public final C8383c f29306a;

    /* JADX INFO: renamed from: b */
    public final AbstractC10107a f29307b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10823a f29308c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7692c f29309d;

    /* JADX INFO: renamed from: e */
    public final AbstractC10547a f29310e;

    /* JADX INFO: renamed from: f */
    public final AbstractC10110d f29311f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7700k f29312g;

    /* JADX INFO: renamed from: lt.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C8383c f29313a;

        /* JADX INFO: renamed from: b */
        public AbstractC10107a f29314b;

        /* JADX INFO: renamed from: c */
        public InterfaceC10823a f29315c;

        /* JADX INFO: renamed from: d */
        public InterfaceC7692c f29316d;

        /* JADX INFO: renamed from: e */
        public AbstractC10547a f29317e;

        /* JADX INFO: renamed from: f */
        public AbstractC10110d f29318f;

        /* JADX INFO: renamed from: g */
        public InterfaceC7700k f29319g;

        @NonNull
        /* JADX INFO: renamed from: h */
        public C7696g m31799h(@NonNull C8383c c8383c, @NonNull InterfaceC7700k interfaceC7700k) {
            this.f29313a = c8383c;
            this.f29319g = interfaceC7700k;
            if (this.f29314b == null) {
                this.f29314b = AbstractC10107a.m40350a();
            }
            if (this.f29315c == null) {
                this.f29315c = new C10824b();
            }
            if (this.f29316d == null) {
                this.f29316d = new C7693d();
            }
            if (this.f29317e == null) {
                this.f29317e = AbstractC10547a.m41745a();
            }
            if (this.f29318f == null) {
                this.f29318f = new C10111e();
            }
            return new C7696g(this);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public AbstractC10547a m31787a() {
        return this.f29310e;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC7692c m31788b() {
        return this.f29309d;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public InterfaceC7700k m31789c() {
        return this.f29312g;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public InterfaceC10823a m31790d() {
        return this.f29308c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C8383c m31791e() {
        return this.f29306a;
    }

    public C7696g(@NonNull a aVar) {
        this.f29306a = aVar.f29313a;
        this.f29307b = aVar.f29314b;
        this.f29308c = aVar.f29315c;
        this.f29309d = aVar.f29316d;
        this.f29310e = aVar.f29317e;
        this.f29311f = aVar.f29318f;
        this.f29312g = aVar.f29319g;
    }
}
