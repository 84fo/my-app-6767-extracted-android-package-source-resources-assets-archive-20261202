package p358p5;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: p5.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C9928j0 {

    /* JADX INFO: renamed from: a */
    public static boolean f37334a = true;

    /* JADX INFO: renamed from: b */
    public static Field f37335b;

    /* JADX INFO: renamed from: c */
    public static boolean f37336c;

    /* JADX INFO: renamed from: p5.j0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m39666a(View view) {
            return view.getTransitionAlpha();
        }

        /* JADX INFO: renamed from: b */
        public static void m39667b(View view, float f10) {
            view.setTransitionAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39658a(@NonNull View view) {
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public float mo39659b(@NonNull View view) {
        if (f37334a) {
            try {
                return a.m39666a(view);
            } catch (NoSuchMethodError unused) {
                f37334a = false;
            }
        }
        return view.getAlpha();
    }

    /* JADX INFO: renamed from: c */
    public void m39660c(@NonNull View view) {
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: d */
    public void mo39661d(@NonNull View view, int i10, int i11, int i12, int i13) {
        throw null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public void mo39662e(@NonNull View view, float f10) {
        if (f37334a) {
            try {
                a.m39667b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f37334a = false;
            }
        }
        view.setAlpha(f10);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* JADX INFO: renamed from: f */
    public void mo39663f(@NonNull View view, int i10) {
        if (!f37336c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f37335b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f37336c = true;
        }
        Field field = f37335b;
        if (field != null) {
            try {
                f37335b.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo39664g(@NonNull View view, @NonNull Matrix matrix) {
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public void mo39665h(@NonNull View view, @NonNull Matrix matrix) {
        throw null;
    }
}
