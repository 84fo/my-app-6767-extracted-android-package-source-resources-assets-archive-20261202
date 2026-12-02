package p143g;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p158h.AbstractC6062a;
import p235k2.C6948c;
import p467u2.C11580c;
import p489uu.AbstractC11917d;
import p605yu.C13419m;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\b&\u0018\u0000 .2\u00020\u0001:\u00037=:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\n\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJQ\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\"\u0010 J)\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\b'\u0010(J%\u0010*\u001a\u00020&\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00028\u0000H\u0007¢\u0006\u0004\b*\u0010+J?\u0010.\u001a\u00020\r\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u001cJ\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00105R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020<068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00108R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030,068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00108R\"\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00108R\u0014\u0010F\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010E¨\u0006G"}, m29992d2 = {"Lg/g;", BuildConfig.FLAVOR, "<init>", "()V", "I", "O", BuildConfig.FLAVOR, "requestCode", "Lh/a;", "contract", "input", "Lk2/c;", "options", BuildConfig.FLAVOR, "k", "(ILh/a;Ljava/lang/Object;Lk2/c;)V", BuildConfig.FLAVOR, "key", "Landroidx/lifecycle/s;", "lifecycleOwner", "Lg/b;", "callback", "Lg/d;", "n", "(Ljava/lang/String;Landroidx/lifecycle/s;Lh/a;Lg/b;)Lg/d;", "o", "(Ljava/lang/String;Lh/a;Lg/b;)Lg/d;", "r", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "outState", "m", "(Landroid/os/Bundle;)V", "savedInstanceState", "l", "resultCode", "Landroid/content/Intent;", "data", BuildConfig.FLAVOR, "f", "(IILandroid/content/Intent;)Z", "result", "g", "(ILjava/lang/Object;)Z", "Lg/g$a;", "callbackAndContract", "h", "(Ljava/lang/String;ILandroid/content/Intent;Lg/g$a;)V", "q", "i", "()I", "rc", "e", "(ILjava/lang/String;)V", BuildConfig.FLAVOR, "a", "Ljava/util/Map;", "rcToKey", "b", "keyToRc", "Lg/g$c;", "c", "keyToLifecycleContainers", BuildConfig.FLAVOR, "d", "Ljava/util/List;", "launchedKeys", "keyToCallback", "parsedPendingResults", "Landroid/os/Bundle;", "pendingResults", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC5480g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, String> rcToKey = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Integer> keyToRc = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, c> keyToLifecycleContainers = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> launchedKeys = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final transient Map<String, a<?>> keyToCallback = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> parsedPendingResults = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Bundle pendingResults = new Bundle();

    /* JADX INFO: renamed from: g.g$a */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR!\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lg/g$a;", "O", BuildConfig.FLAVOR, "Lg/b;", "callback", "Lh/a;", "contract", "<init>", "(Lg/b;Lh/a;)V", "a", "Lg/b;", "()Lg/b;", "b", "Lh/a;", "()Lh/a;", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a<O> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC5475b<O> callback;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC6062a<?, O> contract;

        public a(@NotNull InterfaceC5475b<O> callback, @NotNull AbstractC6062a<?, O> contract) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.callback = callback;
            this.contract = contract;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC5475b<O> m24975a() {
            return this.callback;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AbstractC6062a<?, O> m24976b() {
            return this.contract;
        }
    }

    /* JADX INFO: renamed from: g.g$c */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lg/g$c;", BuildConfig.FLAVOR, "Landroidx/lifecycle/l;", "lifecycle", "<init>", "(Landroidx/lifecycle/l;)V", "Landroidx/lifecycle/p;", "observer", BuildConfig.FLAVOR, "a", "(Landroidx/lifecycle/p;)V", "b", "()V", "Landroidx/lifecycle/l;", "getLifecycle", "()Landroidx/lifecycle/l;", BuildConfig.FLAVOR, "Ljava/util/List;", "observers", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AbstractC0702l lifecycle;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC0710p> observers;

        public c(@NotNull AbstractC0702l lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.lifecycle = lifecycle;
            this.observers = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public final void m24977a(@NotNull InterfaceC0710p observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.lifecycle.mo3678a(observer);
            this.observers.add(observer);
        }

        /* JADX INFO: renamed from: b */
        public final void m24978b() {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                this.lifecycle.mo3681d((InterfaceC0710p) it.next());
            }
            this.observers.clear();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: g.g$d */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"g/g$d", "Lg/d;", "input", "Lk2/c;", "options", BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;Lk2/c;)V", "d", "()V", "Lh/a;", "a", "()Lh/a;", "contract", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class d<I> extends AbstractC5477d<I> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f21448b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC6062a<I, O> f21449c;

        public d(String str, AbstractC6062a<I, O> abstractC6062a) {
            this.f21448b = str;
            this.f21449c = abstractC6062a;
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: a */
        public AbstractC6062a<I, ?> mo5385a() {
            return (AbstractC6062a<I, ?>) this.f21449c;
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: c */
        public void mo5386c(I input, C6948c options) throws Exception {
            Object obj = AbstractC5480g.this.keyToRc.get(this.f21448b);
            Object obj2 = this.f21449c;
            if (obj != null) {
                int iIntValue = ((Number) obj).intValue();
                AbstractC5480g.this.launchedKeys.add(this.f21448b);
                try {
                    AbstractC5480g.this.mo20211k(iIntValue, this.f21449c, input, options);
                    return;
                } catch (Exception e10) {
                    AbstractC5480g.this.launchedKeys.remove(this.f21448b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + obj2 + " and input " + input + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: d */
        public void mo5387d() {
            AbstractC5480g.this.m24974r(this.f21448b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: g.g$e */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"g/g$e", "Lg/d;", "input", "Lk2/c;", "options", BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;Lk2/c;)V", "d", "()V", "Lh/a;", "a", "()Lh/a;", "contract", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class e<I> extends AbstractC5477d<I> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f21451b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC6062a<I, O> f21452c;

        public e(String str, AbstractC6062a<I, O> abstractC6062a) {
            this.f21451b = str;
            this.f21452c = abstractC6062a;
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: a */
        public AbstractC6062a<I, ?> mo5385a() {
            return (AbstractC6062a<I, ?>) this.f21452c;
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: c */
        public void mo5386c(I input, C6948c options) throws Exception {
            Object obj = AbstractC5480g.this.keyToRc.get(this.f21451b);
            Object obj2 = this.f21452c;
            if (obj != null) {
                int iIntValue = ((Number) obj).intValue();
                AbstractC5480g.this.launchedKeys.add(this.f21451b);
                try {
                    AbstractC5480g.this.mo20211k(iIntValue, this.f21452c, input, options);
                    return;
                } catch (Exception e10) {
                    AbstractC5480g.this.launchedKeys.remove(this.f21451b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + obj2 + " and input " + input + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: d */
        public void mo5387d() {
            AbstractC5480g.this.m24974r(this.f21451b);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Integer m24962j() {
        return Integer.valueOf(AbstractC11917d.INSTANCE.mo46089g(2147418112) + 65536);
    }

    /* JADX INFO: renamed from: p */
    public static final void m24963p(AbstractC5480g abstractC5480g, String str, InterfaceC5475b interfaceC5475b, AbstractC6062a abstractC6062a, InterfaceC0716s interfaceC0716s, AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(interfaceC0716s, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (AbstractC0702l.a.ON_START != event) {
            if (AbstractC0702l.a.ON_STOP == event) {
                abstractC5480g.keyToCallback.remove(str);
                return;
            } else {
                if (AbstractC0702l.a.ON_DESTROY == event) {
                    abstractC5480g.m24974r(str);
                    return;
                }
                return;
            }
        }
        abstractC5480g.keyToCallback.put(str, new a<>(interfaceC5475b, abstractC6062a));
        if (abstractC5480g.parsedPendingResults.containsKey(str)) {
            Object obj = abstractC5480g.parsedPendingResults.get(str);
            abstractC5480g.parsedPendingResults.remove(str);
            interfaceC5475b.mo5368a(obj);
        }
        C5474a c5474a = (C5474a) C11580c.m44976a(abstractC5480g.pendingResults, str, C5474a.class);
        if (c5474a != null) {
            abstractC5480g.pendingResults.remove(str);
            interfaceC5475b.mo5368a(abstractC6062a.parseResult(c5474a.getResultCode(), c5474a.getData()));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m24964e(int rc2, String key) {
        this.rcToKey.put(Integer.valueOf(rc2), key);
        this.keyToRc.put(key, Integer.valueOf(rc2));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m24965f(int requestCode, int resultCode, @Nullable Intent data) {
        String str = this.rcToKey.get(Integer.valueOf(requestCode));
        if (str == null) {
            return false;
        }
        m24967h(str, resultCode, data, this.keyToCallback.get(str));
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final <O> boolean m24966g(int requestCode, O result) {
        String str = this.rcToKey.get(Integer.valueOf(requestCode));
        if (str == null) {
            return false;
        }
        a<?> aVar = this.keyToCallback.get(str);
        if ((aVar != null ? aVar.m24975a() : null) == null) {
            this.pendingResults.remove(str);
            this.parsedPendingResults.put(str, result);
            return true;
        }
        InterfaceC5475b<?> interfaceC5475bM24975a = aVar.m24975a();
        Intrinsics.m30302d(interfaceC5475bM24975a, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.launchedKeys.remove(str)) {
            return true;
        }
        interfaceC5475bM24975a.mo5368a(result);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final <O> void m24967h(String key, int resultCode, Intent data, a<O> callbackAndContract) {
        if ((callbackAndContract != null ? callbackAndContract.m24975a() : null) == null || !this.launchedKeys.contains(key)) {
            this.parsedPendingResults.remove(key);
            this.pendingResults.putParcelable(key, new C5474a(resultCode, data));
        } else {
            callbackAndContract.m24975a().mo5368a(callbackAndContract.m24976b().parseResult(resultCode, data));
            this.launchedKeys.remove(key);
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m24968i() {
        for (Number number : C13419m.m51114i(new Function0() { // from class: g.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC5480g.m24962j();
            }
        })) {
            if (!this.rcToKey.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: k */
    public abstract <I, O> void mo20211k(int requestCode, @NotNull AbstractC6062a<I, O> contract, I input, @Nullable C6948c options);

    /* JADX INFO: renamed from: l */
    public final void m24969l(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = savedInstanceState.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = savedInstanceState.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = savedInstanceState.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.launchedKeys.addAll(stringArrayList2);
        }
        Bundle bundle = savedInstanceState.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle != null) {
            this.pendingResults.putAll(bundle);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.keyToRc.containsKey(str)) {
                Integer numRemove = this.keyToRc.remove(str);
                if (!this.pendingResults.containsKey(str)) {
                    C7260h0.m30363d(this.rcToKey).remove(numRemove);
                }
            }
            Integer num = integerArrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
            int iIntValue = num.intValue();
            String str2 = stringArrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            m24964e(iIntValue, str2);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m24970m(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.keyToRc.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.keyToRc.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.launchedKeys));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.pendingResults));
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final <I, O> AbstractC5477d<I> m24971n(@NotNull final String key, @NotNull InterfaceC0716s lifecycleOwner, @NotNull final AbstractC6062a<I, O> contract, @NotNull final InterfaceC5475b<O> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC0702l abstractC0702lMo3649a = lifecycleOwner.mo3649a();
        if (abstractC0702lMo3649a.getState().m3688b(AbstractC0702l.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + abstractC0702lMo3649a.getState() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        m24973q(key);
        c cVar = this.keyToLifecycleContainers.get(key);
        if (cVar == null) {
            cVar = new c(abstractC0702lMo3649a);
        }
        cVar.m24977a(new InterfaceC0710p() { // from class: g.e
            @Override // androidx.p637lifecycle.InterfaceC0710p
            /* JADX INFO: renamed from: g */
            public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
                AbstractC5480g.m24963p(this.f21431a, key, callback, contract, interfaceC0716s, aVar);
            }
        });
        this.keyToLifecycleContainers.put(key, cVar);
        return new d(key, contract);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: o */
    public final <I, O> AbstractC5477d<I> m24972o(@NotNull String key, @NotNull AbstractC6062a<I, O> contract, @NotNull InterfaceC5475b<O> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        m24973q(key);
        this.keyToCallback.put(key, new a<>(callback, contract));
        if (this.parsedPendingResults.containsKey(key)) {
            Object obj = this.parsedPendingResults.get(key);
            this.parsedPendingResults.remove(key);
            callback.mo5368a(obj);
        }
        C5474a c5474a = (C5474a) C11580c.m44976a(this.pendingResults, key, C5474a.class);
        if (c5474a != null) {
            this.pendingResults.remove(key);
            callback.mo5368a(contract.parseResult(c5474a.getResultCode(), c5474a.getData()));
        }
        return new e(key, contract);
    }

    /* JADX INFO: renamed from: q */
    public final void m24973q(String key) {
        if (this.keyToRc.get(key) != null) {
            return;
        }
        m24964e(m24968i(), key);
    }

    /* JADX INFO: renamed from: r */
    public final void m24974r(@NotNull String key) {
        Integer numRemove;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.launchedKeys.contains(key) && (numRemove = this.keyToRc.remove(key)) != null) {
            this.rcToKey.remove(numRemove);
        }
        this.keyToCallback.remove(key);
        if (this.parsedPendingResults.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + this.parsedPendingResults.get(key));
            this.parsedPendingResults.remove(key);
        }
        if (this.pendingResults.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((C5474a) C11580c.m44976a(this.pendingResults, key, C5474a.class)));
            this.pendingResults.remove(key);
        }
        c cVar = this.keyToLifecycleContainers.get(key);
        if (cVar != null) {
            cVar.m24978b();
            this.keyToLifecycleContainers.remove(key);
        }
    }
}
