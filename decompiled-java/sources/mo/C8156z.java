package mo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p457tb.InterfaceC11284g;
import p586y8.C13169a;
import p586y8.C13171c;
import p586y8.InterfaceC13170b;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: mo.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR#\u0010\u0013\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m29992d2 = {"Lmo/z;", "Lmo/k;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", BuildConfig.FLAVOR, "a", "()V", "g", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Lzt/h;", "i", "()Landroid/content/SharedPreferences;", "prefs", "c", "Ljava/lang/String;", "androidId", "d", "appSetId", "device_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8156z implements InterfaceC8141k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String androidId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String appSetId;

    public C8156z(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.prefs = C13941i.m52686a(new Function0() { // from class: mo.v
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8156z.m33118j(this.f30439a);
            }
        });
        this.androidId = m33121g();
        this.appSetId = BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: h */
    public static final CharSequence m33117h(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static final SharedPreferences m33118j(C8156z c8156z) {
        return c8156z.context.getSharedPreferences("com.withpersona.sdk2.prefs", 0);
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m33119k(C8156z c8156z, C13171c c13171c) {
        String strM50379a = c13171c.m50379a();
        Intrinsics.checkNotNullExpressionValue(strM50379a, "getId(...)");
        c8156z.appSetId = strM50379a;
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final void m33120l(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // mo.InterfaceC8141k
    /* JADX INFO: renamed from: a */
    public void mo33095a() {
        if (StringsKt.m30512p0(this.androidId)) {
            InterfaceC13170b interfaceC13170bM50378a = C13169a.m50378a(this.context);
            Intrinsics.checkNotNullExpressionValue(interfaceC13170bM50378a, "getClient(...)");
            Task<C13171c> taskMo49108j = interfaceC13170bM50378a.mo49108j();
            Intrinsics.checkNotNullExpressionValue(taskMo49108j, "getAppSetIdInfo(...)");
            final Function1 function1 = new Function1() { // from class: mo.w
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8156z.m33119k(this.f30440a, (C13171c) obj);
                }
            };
            taskMo49108j.mo12263g(new InterfaceC11284g() { // from class: mo.x
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    C8156z.m33120l(function1, obj);
                }
            });
        }
    }

    @Override // mo.InterfaceC8141k
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo33096b() {
        if (!StringsKt.m30512p0(this.androidId)) {
            return this.androidId;
        }
        if (this.appSetId.length() == 0) {
            mo33095a();
        }
        return this.appSetId;
    }

    /* JADX INFO: renamed from: g */
    public final String m33121g() throws NoSuchAlgorithmException {
        String string = m33122i().getString("ANDROID_ID", null);
        if (string != null && !StringsKt.m30512p0(string)) {
            return string;
        }
        String string2 = Settings.Secure.getString(this.context.getContentResolver(), "android_id");
        if (string2 == null || StringsKt.m30512p0(string2)) {
            return BuildConfig.FLAVOR;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        byte[] bytes = MODEL.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        String str = string2 + C7214m.m30180Z(bArrDigest, BuildConfig.FLAVOR, null, null, 0, null, new Function1() { // from class: mo.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8156z.m33117h(((Byte) obj).byteValue());
            }
        }, 30, null);
        m33122i().edit().putString("ANDROID_ID", str).apply();
        return str;
    }

    /* JADX INFO: renamed from: i */
    public final SharedPreferences m33122i() {
        return (SharedPreferences) this.prefs.getValue();
    }
}
