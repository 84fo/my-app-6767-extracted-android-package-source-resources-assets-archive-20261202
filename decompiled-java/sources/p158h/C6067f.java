package p158h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p143g.C5483j;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0016\u0018\u0000 \n2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\b\n\u0014\u0012\u0015\u0016\u0017\u0018\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, m29992d2 = {"Lh/f;", "Lh/a;", "Lg/j;", "Landroid/net/Uri;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lg/j;)Landroid/content/Intent;", "Lh/a$a;", "b", "(Landroid/content/Context;Lg/j;)Lh/a$a;", BuildConfig.FLAVOR, "resultCode", "intent", "d", "(ILandroid/content/Intent;)Landroid/net/Uri;", "h", "g", "c", "f", "e", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C6067f extends AbstractC6062a<C5483j, Uri> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h.f$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00118\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lh/f$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "c", "()Z", "e", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)Z", "Landroid/content/pm/ResolveInfo;", "a", "(Landroid/content/Context;)Landroid/content/pm/ResolveInfo;", "Lh/f$h;", "input", BuildConfig.FLAVOR, "b", "(Lh/f$h;)Ljava/lang/String;", "GMS_ACTION_PICK_IMAGES", "Ljava/lang/String;", "GMS_EXTRA_PICK_IMAGES_MAX", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final ResolveInfo m26546a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final String m26547b(@NotNull h input) {
            Intrinsics.checkNotNullParameter(input, "input");
            if (input instanceof d) {
                return "image/*";
            }
            if (input instanceof g) {
                return "video/*";
            }
            if (input instanceof f) {
                return ((f) input).m26552a();
            }
            if (input instanceof c) {
                return null;
            }
            throw new C13944l();
        }

        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: c */
        public final boolean m26548c() {
            return m26550e();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m26549d(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return m26546a(context) != null;
        }

        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: e */
        public final boolean m26550e() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                return true;
            }
            return i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: h.f$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m29992d2 = {"Lh/f$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "()I", "value", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: h.f$b$a */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {"Lh/f$b$a;", "Lh/f$b;", "<init>", "()V", BuildConfig.FLAVOR, "b", "I", "a", "()I", "value", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f23343a = new a();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public static final int value = 1;

            public a() {
                super(null);
            }

            @Override // p158h.C6067f.b
            /* JADX INFO: renamed from: a */
            public int mo26551a() {
                return value;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo26551a();

        public b() {
        }
    }

    /* JADX INFO: renamed from: h.f$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lh/f$c;", "Lh/f$h;", "<init>", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class c implements h {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final c f23345a = new c();
    }

    /* JADX INFO: renamed from: h.f$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lh/f$d;", "Lh/f$h;", "<init>", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class d implements h {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final d f23346a = new d();
    }

    /* JADX INFO: renamed from: h.f$e */
    @Metadata(m29991d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m29992d2 = {"Lh/f$e;", BuildConfig.FLAVOR, "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class e {
    }

    /* JADX INFO: renamed from: h.f$f */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lh/f$f;", "Lh/f$h;", BuildConfig.FLAVOR, "mimeType", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class f implements h {
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m26552a() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: h.f$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lh/f$g;", "Lh/f$h;", "<init>", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class g implements h {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final g f23347a = new g();
    }

    /* JADX INFO: renamed from: h.f$h */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0004\u0002\u0003\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m29992d2 = {"Lh/f$h;", BuildConfig.FLAVOR, "Lh/f$c;", "Lh/f$d;", "Lh/f$f;", "Lh/f$g;", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public interface h {
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public static final boolean m26542c() {
        return INSTANCE.m26548c();
    }

    @Override // p158h.AbstractC6062a
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Intent createIntent(@NotNull Context context, @NotNull C5483j input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Companion companion = INSTANCE;
        if (companion.m26550e()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(companion.m26547b(input.getMediaType()));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.getDefaultTab().mo26551a());
            if (input.getIsCustomAccentColorApplied()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", input.getAccentColor());
            }
            if (Build.VERSION.SDK_INT >= 33) {
                input.m24991d();
            }
            return intent;
        }
        if (!companion.m26549d(context)) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(companion.m26547b(input.getMediaType()));
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoM26546a = companion.m26546a(context);
        if (resolveInfoM26546a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo = resolveInfoM26546a.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(companion.m26547b(input.getMediaType()));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", input.getDefaultTab().mo26551a());
        if (input.getIsCustomAccentColorApplied()) {
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_ACCENT_COLOR", input.getAccentColor());
        }
        return intent3;
    }

    @Override // p158h.AbstractC6062a
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC6062a.a<Uri> getSynchronousResult(@NotNull Context context, @NotNull C5483j input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // p158h.AbstractC6062a
    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Uri parseResult(int resultCode, @Nullable Intent intent) {
        if (resultCode != -1) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        return data == null ? (Uri) CollectionsKt.firstOrNull(C6063b.INSTANCE.m26531a(intent)) : data;
    }
}
