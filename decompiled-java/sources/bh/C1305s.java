package bh;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.p637lifecycle.C0695h0;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p340ok.C9721q;
import p340ok.C9727w;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bh.s */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lbh/s;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "c", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1305s {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1305s f5517a = new C1305s();

    /* JADX INFO: renamed from: bh.s$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"bh/s$a", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onStart", "(Landroidx/lifecycle/s;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC0690f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f5518a;

        public a(Context context) {
            this.f5518a = context;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onDestroy(InterfaceC0716s interfaceC0716s) {
            super.onDestroy(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onResume(InterfaceC0716s interfaceC0716s) {
            super.onResume(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            C1305s.m6878a(this.f5518a);
            C0695h0.INSTANCE.m3658a().mo3649a().mo3681d(this);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onStop(InterfaceC0716s interfaceC0716s) {
            super.onStop(interfaceC0716s);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m6878a(@NotNull Context context) {
        SharedPreferences sharedPreferencesM6759U;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1336h.m7066a().mo7369q4() || (string = (sharedPreferencesM6759U = C1250b1.m6759U(context)).getString("channel", BuildConfig.FLAVOR)) == null || string.length() == 0) {
            return;
        }
        Intrinsics.checkNotNull(sharedPreferencesM6759U);
        SharedPreferences.Editor editorEdit = sharedPreferencesM6759U.edit();
        editorEdit.remove("channel");
        editorEdit.apply();
        C9721q.m38948h("ChannelUtils", "Burned channel preference: " + string);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6879b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1336h.m7066a().mo7369q4()) {
            C0695h0.INSTANCE.m3658a().mo3649a().mo3678a(new a(context));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6880c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1336h.m7066a().mo7369q4() || Intrinsics.m30301c(C9727w.m38985a(context), "foreground")) {
            return true;
        }
        C9721q.m38948h("ChannelUtils", "Background launch detected, skipping channel burn");
        return false;
    }
}
