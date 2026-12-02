package p371q;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p374q2.C10220a;

/* JADX INFO: renamed from: q.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C10181l0 {

    /* JADX INFO: renamed from: a */
    public static final int[] f38272a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    public static final int[] f38273b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f38274c = new Rect();

    /* JADX INFO: renamed from: q.l0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final boolean f38275a;

        /* JADX INFO: renamed from: b */
        public static final Method f38276b;

        /* JADX INFO: renamed from: c */
        public static final Field f38277c;

        /* JADX INFO: renamed from: d */
        public static final Field f38278d;

        /* JADX INFO: renamed from: e */
        public static final Field f38279e;

        /* JADX INFO: renamed from: f */
        public static final Field f38280f;

        /* JADX WARN: Code duplicated, block: B:25:0x004a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0057  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z10;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField("right");
                            try {
                                field4 = cls.getField("bottom");
                                z10 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z10 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f38276b = method;
                            f38277c = field;
                            f38278d = field2;
                            f38279e = field3;
                            f38280f = field4;
                            f38275a = true;
                            return;
                        }
                        f38276b = null;
                        f38277c = null;
                        f38278d = null;
                        f38279e = null;
                        f38280f = null;
                        f38275a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f38276b = method;
                            f38277c = field;
                            f38278d = field2;
                            f38279e = field3;
                            f38280f = field4;
                            f38275a = true;
                            return;
                        }
                        f38276b = null;
                        f38277c = null;
                        f38278d = null;
                        f38279e = null;
                        f38280f = null;
                        f38275a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f38276b = method;
                            f38277c = field;
                            f38278d = field2;
                            f38279e = field3;
                            f38280f = field4;
                            f38275a = true;
                            return;
                        }
                        f38276b = null;
                        f38277c = null;
                        f38278d = null;
                        f38279e = null;
                        f38280f = null;
                        f38275a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f38276b = method;
                        f38277c = field;
                        f38278d = field2;
                        f38279e = field3;
                        f38280f = field4;
                        f38275a = true;
                        return;
                    }
                    f38276b = null;
                    f38277c = null;
                    f38278d = null;
                    f38279e = null;
                    f38280f = null;
                    f38275a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f38276b = method;
                        f38277c = field;
                        f38278d = field2;
                        f38279e = field3;
                        f38280f = field4;
                        f38275a = true;
                        return;
                    }
                    f38276b = null;
                    f38277c = null;
                    f38278d = null;
                    f38279e = null;
                    f38280f = null;
                    f38275a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f38276b = method;
                        f38277c = field;
                        f38278d = field2;
                        f38279e = field3;
                        f38280f = field4;
                        f38275a = true;
                        return;
                    }
                    f38276b = null;
                    f38277c = null;
                    f38278d = null;
                    f38279e = null;
                    f38280f = null;
                    f38275a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z10) {
                f38276b = method;
                f38277c = field;
                f38278d = field2;
                f38279e = field3;
                f38280f = field4;
                f38275a = true;
                return;
            }
            f38276b = null;
            f38277c = null;
            f38278d = null;
            f38279e = null;
            f38280f = null;
            f38275a = false;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public static Rect m40709a(@NonNull Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f38275a) {
                try {
                    Object objInvoke = f38276b.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(f38277c.getInt(objInvoke), f38278d.getInt(objInvoke), f38279e.getInt(objInvoke), f38280f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return C10181l0.f38274c;
        }
    }

    /* JADX INFO: renamed from: q.l0$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Insets m40710a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static boolean m40704a(@NonNull Drawable drawable) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m40705b(@NonNull Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        m40706c(drawable);
    }

    /* JADX INFO: renamed from: c */
    public static void m40706c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f38272a);
        } else {
            drawable.setState(f38273b);
        }
        drawable.setState(state);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static Rect m40707d(@NonNull Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.m40709a(C10220a.m40954q(drawable));
        }
        Insets insetsM40710a = b.m40710a(drawable);
        return new Rect(insetsM40710a.left, insetsM40710a.top, insetsM40710a.right, insetsM40710a.bottom);
    }

    /* JADX INFO: renamed from: e */
    public static PorterDuff.Mode m40708e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
