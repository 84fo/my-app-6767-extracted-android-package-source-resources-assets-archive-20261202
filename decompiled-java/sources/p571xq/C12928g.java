package p571xq;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p204j.ActivityC6690b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a\u0011\u0010\u0012\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0006\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0007*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, m29992d2 = {"Landroid/content/Context;", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)Ljava/lang/String;", BuildConfig.FLAVOR, "e", "(Landroid/content/Context;)Z", "Lj/b;", "h", "(Landroid/content/Context;)Lj/b;", "Landroidx/lifecycle/s;", "i", "(Landroid/content/Context;)Landroidx/lifecycle/s;", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;)V", "j", "g", "f", "a", "activity", "c", "lifecycleOwner", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12928g {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final ActivityC6690b m49496a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof ActivityC6690b) {
            return (ActivityC6690b) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m49496a(baseContext);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m49497b(@NotNull Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "<this>");
        int i10 = context.getApplicationInfo().labelRes;
        if (i10 == 0) {
            try {
                CharSequence charSequence = context.getApplicationInfo().nonLocalizedLabel;
                return (charSequence == null || (string = charSequence.toString()) == null) ? context.getApplicationInfo().loadLabel(context.getPackageManager()).toString() : string;
            } catch (PackageManager.NameNotFoundException unused) {
                return BuildConfig.FLAVOR;
            }
        }
        String string2 = context.getString(i10);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final InterfaceC0716s m49498c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return m49496a(context);
    }

    /* JADX INFO: renamed from: d */
    public static final void m49499d(@NotNull Context context) {
        View currentFocus;
        Intrinsics.checkNotNullParameter(context, "<this>");
        ActivityC6690b activityC6690bM49496a = m49496a(context);
        if (activityC6690bM49496a == null || (currentFocus = activityC6690bM49496a.getCurrentFocus()) == null) {
            return;
        }
        Object systemService = context.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m49500e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m49501f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.microphone");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m49502g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return ((AccessibilityManager) systemService).isEnabled();
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final ActivityC6690b m49503h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ActivityC6690b activityC6690bM49496a = m49496a(context);
        if (activityC6690bM49496a != null) {
            return activityC6690bM49496a;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final InterfaceC0716s m49504i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ActivityC6690b activityC6690bM49496a = m49496a(context);
        if (activityC6690bM49496a != null) {
            return activityC6690bM49496a;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: j */
    public static final void m49505j(@NotNull Context context) {
        View currentFocus;
        Intrinsics.checkNotNullParameter(context, "<this>");
        ActivityC6690b activityC6690bM49496a = m49496a(context);
        if (activityC6690bM49496a == null || (currentFocus = activityC6690bM49496a.getCurrentFocus()) == null) {
            return;
        }
        Object systemService = context.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(currentFocus, 1);
        }
    }
}
