package p268l9;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.AbstractC1806a;
import com.google.android.gms.tasks.Task;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import p268l9.C7480a.d;
import p291m9.AbstractC7966u;
import p291m9.BinderC7923f1;
import p291m9.C7905a;
import p291m9.C7906a0;
import p291m9.C7909b;
import p291m9.C7921f;
import p291m9.C7934j0;
import p291m9.C7936k;
import p291m9.C7939l;
import p291m9.C7949o0;
import p291m9.C7951p;
import p291m9.InterfaceC7960s;
import p291m9.ServiceConnectionC7942m;
import p329o9.AbstractC9132d;
import p329o9.C9138f;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: l9.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7486g<O extends C7480a.d> implements InterfaceC7488i<O> {

    /* JADX INFO: renamed from: a */
    public final Context f28703a;

    /* JADX INFO: renamed from: b */
    public final String f28704b;

    /* JADX INFO: renamed from: c */
    public final C7480a f28705c;

    /* JADX INFO: renamed from: d */
    public final C7480a.d f28706d;

    /* JADX INFO: renamed from: e */
    public final C7909b f28707e;

    /* JADX INFO: renamed from: f */
    public final Looper f28708f;

    /* JADX INFO: renamed from: g */
    public final int f28709g;

    /* JADX INFO: renamed from: h */
    public final AbstractC7487h f28710h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC7960s f28711i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final C7921f f28712j;

    /* JADX INFO: renamed from: l9.g$a */
    public static class a {

        /* JADX INFO: renamed from: c */
        @NonNull
        public static final a f28713c = new C14130a().m31223a();

        /* JADX INFO: renamed from: a */
        @NonNull
        public final InterfaceC7960s f28714a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final Looper f28715b;

        /* JADX INFO: renamed from: l9.g$a$a, reason: collision with other inner class name */
        public static class C14130a {

            /* JADX INFO: renamed from: a */
            public InterfaceC7960s f28716a;

            /* JADX INFO: renamed from: b */
            public Looper f28717b;

            /* JADX WARN: Multi-variable type inference failed */
            @NonNull
            /* JADX INFO: renamed from: a */
            public a m31223a() {
                if (this.f28716a == null) {
                    this.f28716a = new C7905a();
                }
                if (this.f28717b == null) {
                    this.f28717b = Looper.getMainLooper();
                }
                return new a(this.f28716a, this.f28717b);
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public C14130a m31224b(@NonNull InterfaceC7960s interfaceC7960s) {
                C9177s.m37508m(interfaceC7960s, "StatusExceptionMapper must not be null.");
                this.f28716a = interfaceC7960s;
                return this;
            }
        }

        public a(InterfaceC7960s interfaceC7960s, Account account, Looper looper) {
            this.f28714a = interfaceC7960s;
            this.f28715b = looper;
        }
    }

    public AbstractC7486g(@NonNull Activity activity, @NonNull C7480a<O> c7480a, @NonNull O o10, @NonNull a aVar) {
        this(activity, activity, c7480a, o10, aVar);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: A */
    public <A extends C7480a.b> Task<Void> m31204A(@NonNull C7951p<A, ?> c7951p) {
        C9177s.m37507l(c7951p);
        C9177s.m37508m(c7951p.f29983a.m32560b(), "Listener has already been released.");
        C9177s.m37508m(c7951p.f29984b.m32605a(), "Listener has already been released.");
        return this.f28712j.m32474y(this, c7951p.f29983a, c7951p.f29984b, c7951p.f29985c);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: B */
    public Task<Boolean> m31205B(@NonNull C7936k.a<?> aVar, int i10) {
        C9177s.m37508m(aVar, "Listener key cannot be null.");
        return this.f28712j.m32475z(this, aVar, i10);
    }

    @NonNull
    /* JADX INFO: renamed from: C */
    public <A extends C7480a.b, T extends AbstractC1806a<? extends InterfaceC7495p, A>> T m31206C(@NonNull T t8) {
        m31217N(1, t8);
        return t8;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: D */
    public <TResult, A extends C7480a.b> Task<TResult> m31207D(@NonNull AbstractC7966u<A, TResult> abstractC7966u) {
        return m31218O(1, abstractC7966u);
    }

    /* JADX INFO: renamed from: E */
    public String m31208E(@NonNull Context context) {
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: F */
    public O m31209F() {
        return (O) this.f28706d;
    }

    @NonNull
    /* JADX INFO: renamed from: G */
    public Context m31210G() {
        return this.f28703a;
    }

    /* JADX INFO: renamed from: H */
    public String m31211H() {
        return this.f28704b;
    }

    @NonNull
    /* JADX INFO: renamed from: I */
    public Looper m31212I() {
        return this.f28708f;
    }

    @NonNull
    /* JADX INFO: renamed from: J */
    public <L> C7936k<L> m31213J(@NonNull L l10, @NonNull String str) {
        return C7939l.m32545a(l10, this.f28708f, str);
    }

    /* JADX INFO: renamed from: K */
    public final int m31214K() {
        return this.f28709g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final C7480a.f m31215L(Looper looper, C7934j0 c7934j0) {
        C9138f c9138fM37417a = mo26051x().m37417a();
        C7480a.f fVarMo23878a = ((C7480a.a) C9177s.m37507l(this.f28705c.m31182a())).mo23878a(this.f28703a, looper, c9138fM37417a, this.f28706d, c7934j0, c7934j0);
        String strM31211H = m31211H();
        if (strM31211H != null && (fVarMo23878a instanceof AbstractC9132d)) {
            ((AbstractC9132d) fVarMo23878a).setAttributionTag(strM31211H);
        }
        if (strM31211H != null && (fVarMo23878a instanceof ServiceConnectionC7942m)) {
            ((ServiceConnectionC7942m) fVarMo23878a).m32552d(strM31211H);
        }
        return fVarMo23878a;
    }

    /* JADX INFO: renamed from: M */
    public final BinderC7923f1 m31216M(Context context, Handler handler) {
        return new BinderC7923f1(context, handler, mo26051x().m37417a());
    }

    /* JADX INFO: renamed from: N */
    public final AbstractC1806a m31217N(int i10, @NonNull AbstractC1806a abstractC1806a) {
        abstractC1806a.m9761l();
        this.f28712j.m32457E(this, i10, abstractC1806a);
        return abstractC1806a;
    }

    /* JADX INFO: renamed from: O */
    public final Task m31218O(int i10, @NonNull AbstractC7966u abstractC7966u) {
        C11292k c11292k = new C11292k();
        this.f28712j.m32458F(this, i10, abstractC7966u, c11292k, this.f28711i);
        return c11292k.m44262a();
    }

    @Override // p268l9.InterfaceC7488i
    @NonNull
    /* JADX INFO: renamed from: v */
    public final C7909b<O> mo31219v() {
        return this.f28707e;
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public AbstractC7487h m31220w() {
        return this.f28710h;
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public C9138f.a mo26051x() {
        Account accountM31185K2;
        GoogleSignInAccount googleSignInAccountM31186z2;
        GoogleSignInAccount googleSignInAccountM31186z3;
        C9138f.a aVar = new C9138f.a();
        C7480a.d dVar = this.f28706d;
        if (!(dVar instanceof C7480a.d.b) || (googleSignInAccountM31186z3 = ((C7480a.d.b) dVar).m31186z2()) == null) {
            C7480a.d dVar2 = this.f28706d;
            accountM31185K2 = dVar2 instanceof C7480a.d.a ? ((C7480a.d.a) dVar2).m31185K2() : null;
        } else {
            accountM31185K2 = googleSignInAccountM31186z3.m9703K2();
        }
        aVar.m37420d(accountM31185K2);
        C7480a.d dVar3 = this.f28706d;
        Set<Scope> setM9701G3 = (!(dVar3 instanceof C7480a.d.b) || (googleSignInAccountM31186z2 = ((C7480a.d.b) dVar3).m31186z2()) == null) ? Collections.EMPTY_SET : googleSignInAccountM31186z2.m9701G3();
        aVar.m37419c(setM9701G3);
        aVar.m37421e(this.f28703a.getClass().getName());
        aVar.m37418b(this.f28703a.getPackageName());
        return aVar;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: y */
    public <TResult, A extends C7480a.b> Task<TResult> m31221y(@NonNull AbstractC7966u<A, TResult> abstractC7966u) {
        return m31218O(2, abstractC7966u);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: z */
    public <TResult, A extends C7480a.b> Task<TResult> m31222z(@NonNull AbstractC7966u<A, TResult> abstractC7966u) {
        return m31218O(0, abstractC7966u);
    }

    public AbstractC7486g(@NonNull Context context, Activity activity, C7480a c7480a, C7480a.d dVar, a aVar) {
        C9177s.m37508m(context, "Null context is not permitted.");
        C9177s.m37508m(c7480a, "Api must not be null.");
        C9177s.m37508m(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) C9177s.m37508m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f28703a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : m31208E(context);
        this.f28704b = attributionTag;
        this.f28705c = c7480a;
        this.f28706d = dVar;
        this.f28708f = aVar.f28715b;
        C7909b c7909bM32427a = C7909b.m32427a(c7480a, dVar, attributionTag);
        this.f28707e = c7909bM32427a;
        this.f28710h = new C7949o0(this);
        C7921f c7921fM32455v = C7921f.m32455v(context2);
        this.f28712j = c7921fM32455v;
        this.f28709g = c7921fM32455v.m32471l();
        this.f28711i = aVar.f28714a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C7906a0.m32415u(activity, c7921fM32455v, c7909bM32427a);
        }
        c7921fM32455v.m32462J(this);
    }

    public AbstractC7486g(@NonNull Context context, @NonNull C7480a<O> c7480a, @NonNull O o10, @NonNull a aVar) {
        this(context, null, c7480a, o10, aVar);
    }

    @Deprecated
    public AbstractC7486g(@NonNull Context context, @NonNull C7480a<O> c7480a, @NonNull O o10, @NonNull InterfaceC7960s interfaceC7960s) {
        a.C14130a c14130a = new a.C14130a();
        c14130a.m31224b(interfaceC7960s);
        this(context, c7480a, o10, c14130a.m31223a());
    }
}
