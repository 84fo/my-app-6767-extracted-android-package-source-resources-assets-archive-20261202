package p223jk;

import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeGLInterface;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7265k;

/* JADX INFO: renamed from: jk.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Ljk/b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "Lkotlin/Function0;", "b", "Lkotlin/jvm/functions/Function0;", "getScreenTimeStartByGuacDelegate", "()Lkotlin/jvm/functions/Function0;", "setScreenTimeStartByGuacDelegate", "(Lkotlin/jvm/functions/Function0;)V", "screenTimeStartByGuacDelegate", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6889b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6889b f27132a = new C6889b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static Function0<Unit> screenTimeStartByGuacDelegate = a.f27134a;

    /* JADX INFO: renamed from: jk.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function0<Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f27134a = new a();

        public a() {
            super(0, NativeGLInterface.class, "screenTimeStartByGuac", "screenTimeStartByGuac()V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m28950d() {
            NativeGLInterface.screenTimeStartByGuac();
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m28950d();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28949a() {
        screenTimeStartByGuacDelegate.invoke();
    }
}
