package p223jk;

import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.model.DeviceParams;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jk.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR4\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u001c8\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0016\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR.\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00158\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001a¨\u0006-"}, m29992d2 = {"Ljk/d;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "externalDirectory", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;)V", "internalDirectory", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "preferencesFile", "e", "Lcom/roblox/engine/jni/model/DeviceParams;", "deviceParams", "c", "(Lcom/roblox/engine/jni/model/DeviceParams;)V", "url", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getNativeSetExternalDirectoryDelegate", "()Lkotlin/jvm/functions/Function1;", "setNativeSetExternalDirectoryDelegate", "(Lkotlin/jvm/functions/Function1;)V", "nativeSetExternalDirectoryDelegate", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "getNativeSetBaseDataDirectoriesDelegate", "()Lkotlin/jvm/functions/Function2;", "setNativeSetBaseDataDirectoriesDelegate", "(Lkotlin/jvm/functions/Function2;)V", "nativeSetBaseDataDirectoriesDelegate", "getNativeSetPreferencesFileDelegate", "setNativeSetPreferencesFileDelegate", "nativeSetPreferencesFileDelegate", "getNativeSetDeviceInfoDelegate", "setNativeSetDeviceInfoDelegate", "nativeSetDeviceInfoDelegate", "f", "getNativeGetCookiesInNetscapeFormatDelegate", "setNativeGetCookiesInNetscapeFormatDelegate", "nativeGetCookiesInNetscapeFormatDelegate", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6891d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6891d f27138a = new C6891d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super String, Unit> nativeSetExternalDirectoryDelegate = d.f27147a;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static Function2<? super String, ? super String, Unit> nativeSetBaseDataDirectoriesDelegate = b.f27145a;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super String, Unit> nativeSetPreferencesFileDelegate = e.f27148a;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super DeviceParams, Unit> nativeSetDeviceInfoDelegate = c.f27146a;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super String, String> nativeGetCookiesInNetscapeFormatDelegate = a.f27144a;

    /* JADX INFO: renamed from: jk.d$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function1<String, String> {

        /* JADX INFO: renamed from: a */
        public static final a f27144a = new a();

        public a() {
            super(1, NativeSettingsInterface.class, "nativeGetCookiesInNetscapeFormat", "nativeGetCookiesInNetscapeFormat(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return NativeSettingsInterface.nativeGetCookiesInNetscapeFormat(str);
        }
    }

    /* JADX INFO: renamed from: jk.d$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements Function2<String, String, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f27145a = new b();

        public b() {
            super(2, NativeSettingsInterface.class, "nativeSetBaseDataDirectories", "nativeSetBaseDataDirectories(Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m28959d(String str, String str2) {
            NativeSettingsInterface.nativeSetBaseDataDirectories(str, str2);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            m28959d(str, str2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: jk.d$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements Function1<DeviceParams, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f27146a = new c();

        public c() {
            super(1, NativeSettingsInterface.class, "nativeSetDeviceInfo", "nativeSetDeviceInfo(Lcom/roblox/engine/jni/model/DeviceParams;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m28960d(DeviceParams deviceParams) {
            NativeSettingsInterface.nativeSetDeviceInfo(deviceParams);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DeviceParams deviceParams) {
            m28960d(deviceParams);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: jk.d$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d extends C7265k implements Function1<String, Unit> {

        /* JADX INFO: renamed from: a */
        public static final d f27147a = new d();

        public d() {
            super(1, NativeSettingsInterface.class, "nativeSetExternalDirectory", "nativeSetExternalDirectory(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m28961d(String str) {
            NativeSettingsInterface.nativeSetExternalDirectory(str);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m28961d(str);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: jk.d$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class e extends C7265k implements Function1<String, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f27148a = new e();

        public e() {
            super(1, NativeSettingsInterface.class, "nativeSetPreferencesFile", "nativeSetPreferencesFile(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m28962d(String str) {
            NativeSettingsInterface.nativeSetPreferencesFile(str);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m28962d(str);
            return Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m28953a(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return nativeGetCookiesInNetscapeFormatDelegate.invoke(url);
    }

    /* JADX INFO: renamed from: b */
    public static final void m28954b(@NotNull String internalDirectory, @NotNull String externalDirectory) {
        Intrinsics.checkNotNullParameter(internalDirectory, "internalDirectory");
        Intrinsics.checkNotNullParameter(externalDirectory, "externalDirectory");
        nativeSetBaseDataDirectoriesDelegate.invoke(internalDirectory, externalDirectory);
    }

    /* JADX INFO: renamed from: c */
    public static final void m28955c(@NotNull DeviceParams deviceParams) {
        Intrinsics.checkNotNullParameter(deviceParams, "deviceParams");
        nativeSetDeviceInfoDelegate.invoke(deviceParams);
    }

    /* JADX INFO: renamed from: d */
    public static final void m28956d(@NotNull String externalDirectory) {
        Intrinsics.checkNotNullParameter(externalDirectory, "externalDirectory");
        nativeSetExternalDirectoryDelegate.invoke(externalDirectory);
    }

    /* JADX INFO: renamed from: e */
    public static final void m28957e(@NotNull String preferencesFile) {
        Intrinsics.checkNotNullParameter(preferencesFile, "preferencesFile");
        nativeSetPreferencesFileDelegate.invoke(preferencesFile);
    }
}
