package p124f7;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParserException;
import p232k.C6936a;
import p261l2.C7418b;
import p299n2.C8591h;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000f\u001a\u00020\t*\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0018\u00010\rR\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0012\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0018\u0010\u0019\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Landroid/content/Context;", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)D", BuildConfig.FLAVOR, "g", "(Landroid/content/Context;)J", BuildConfig.FLAVOR, "resId", "Landroid/graphics/drawable/Drawable;", "c", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "Landroid/content/res/Resources;", "Landroid/content/res/Resources$Theme;", "theme", "d", "(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;", "resources", "f", "(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;", "Landroidx/lifecycle/l;", "e", "(Landroid/content/Context;)Landroidx/lifecycle/l;", "b", "(Landroid/content/Context;)Landroid/content/Context;", "application", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4951e {
    /* JADX INFO: renamed from: a */
    public static final double m23727a(@NotNull Context context) {
        try {
            Object objM30991k = C7418b.m30991k(context, ActivityManager.class);
            Intrinsics.checkNotNull(objM30991k);
            return ((ActivityManager) objM30991k).isLowRamDevice() ? 0.15d : 0.2d;
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Context m23728b(@NotNull Context context) {
        return context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final Drawable m23729c(@NotNull Context context, int i10) {
        Drawable drawableM29095b = C6936a.m29095b(context, i10);
        if (drawableM29095b != null) {
            return drawableM29095b;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final Drawable m23730d(@NotNull Resources resources, int i10, @Nullable Resources.Theme theme) {
        Drawable drawableM35376e = C8591h.m35376e(resources, i10, theme);
        if (drawableM35376e != null) {
            return drawableM35376e;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static final AbstractC0702l m23731e(@Nullable Context context) {
        Object baseContext = context;
        while (!(baseContext instanceof InterfaceC0716s)) {
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return ((InterfaceC0716s) baseContext).mo3649a();
    }

    @SuppressLint({"ResourceType"})
    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Drawable m23732f(@NotNull Context context, @NotNull Resources resources, int i10) throws XmlPullParserException, IOException {
        XmlResourceParser xml = resources.getXml(i10);
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next == 2) {
            return m23730d(resources, i10, context.getTheme());
        }
        throw new XmlPullParserException("No start tag found.");
    }

    /* JADX INFO: renamed from: g */
    public static final long m23733g(@NotNull Context context) {
        int largeMemoryClass;
        try {
            Object objM30991k = C7418b.m30991k(context, ActivityManager.class);
            Intrinsics.checkNotNull(objM30991k);
            ActivityManager activityManager = (ActivityManager) objM30991k;
            largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        } catch (Exception unused) {
            largeMemoryClass = Barcode.FORMAT_QR_CODE;
        }
        return ((long) largeMemoryClass) * 1048576;
    }
}
