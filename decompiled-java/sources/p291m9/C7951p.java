package p291m9;

import androidx.annotation.NonNull;
import p242k9.C7042d;
import p268l9.C7480a;
import p268l9.C7480a.b;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.p */
/* JADX INFO: loaded from: classes.dex */
public class C7951p<A extends C7480a.b, L> {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final AbstractC7948o<A, L> f29983a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final AbstractC7972w f29984b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Runnable f29985c;

    /* JADX INFO: renamed from: m9.p$a */
    public static class a<A extends C7480a.b, L> {

        /* JADX INFO: renamed from: a */
        public InterfaceC7954q f29986a;

        /* JADX INFO: renamed from: b */
        public InterfaceC7954q f29987b;

        /* JADX INFO: renamed from: d */
        public C7936k f29989d;

        /* JADX INFO: renamed from: e */
        public C7042d[] f29990e;

        /* JADX INFO: renamed from: g */
        public int f29992g;

        /* JADX INFO: renamed from: c */
        public Runnable f29988c = new Runnable() { // from class: m9.x0
            @Override // java.lang.Runnable
            public final void run() {
            }
        };

        /* JADX INFO: renamed from: f */
        public boolean f29991f = true;

        public /* synthetic */ a(C7907a1 c7907a1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C7951p<A, L> m32569a() {
            C9177s.m37497b(this.f29986a != null, "Must set register function");
            C9177s.m37497b(this.f29987b != null, "Must set unregister function");
            C9177s.m37497b(this.f29989d != null, "Must set holder");
            return new C7951p<>(new C7979y0(this, this.f29989d, this.f29990e, this.f29991f, this.f29992g), new C7982z0(this, (C7936k.a) C9177s.m37508m(this.f29989d.m32541b(), "Key must not be null")), this.f29988c, null);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a<A, L> m32570b(@NonNull InterfaceC7954q<A, C11292k<Void>> interfaceC7954q) {
            this.f29986a = interfaceC7954q;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a<A, L> m32571c(boolean z10) {
            this.f29991f = z10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a<A, L> m32572d(@NonNull C7042d... c7042dArr) {
            this.f29990e = c7042dArr;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public a<A, L> m32573e(int i10) {
            this.f29992g = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public a<A, L> m32574f(@NonNull InterfaceC7954q<A, C11292k<Boolean>> interfaceC7954q) {
            this.f29987b = interfaceC7954q;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public a<A, L> m32575g(@NonNull C7936k<L> c7936k) {
            this.f29989d = c7936k;
            return this;
        }
    }

    public /* synthetic */ C7951p(AbstractC7948o abstractC7948o, AbstractC7972w abstractC7972w, Runnable runnable, C7911b1 c7911b1) {
        this.f29983a = abstractC7948o;
        this.f29984b = abstractC7972w;
        this.f29985c = runnable;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <A extends C7480a.b, L> a<A, L> m32566a() {
        return new a<>(null);
    }
}
