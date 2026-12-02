package p371q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p261l2.C7418b;
import p281m.C7727a;
import p374q2.C10220a;
import p377q5.C10233f;
import p519w1.C12402g;
import p519w1.C12404i;
import p519w1.C12405j;
import p519w1.C12406k;

/* JADX INFO: renamed from: q.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10195s0 {

    /* JADX INFO: renamed from: i */
    public static C10195s0 f38378i;

    /* JADX INFO: renamed from: a */
    public WeakHashMap<Context, C12406k<ColorStateList>> f38380a;

    /* JADX INFO: renamed from: b */
    public C12405j<String, b> f38381b;

    /* JADX INFO: renamed from: c */
    public C12406k<String> f38382c;

    /* JADX INFO: renamed from: d */
    public final WeakHashMap<Context, C12402g<WeakReference<Drawable.ConstantState>>> f38383d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e */
    public TypedValue f38384e;

    /* JADX INFO: renamed from: f */
    public boolean f38385f;

    /* JADX INFO: renamed from: g */
    public c f38386g;

    /* JADX INFO: renamed from: h */
    public static final PorterDuff.Mode f38377h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j */
    public static final a f38379j = new a(6);

    /* JADX INFO: renamed from: q.s0$a */
    public static class a extends C12404i<Integer, PorterDuffColorFilter> {
        public a(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: l */
        public static int m40837l(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: m */
        public PorterDuffColorFilter m40838m(int i10, PorterDuff.Mode mode) {
            return m47891d(Integer.valueOf(m40837l(i10, mode)));
        }

        /* JADX INFO: renamed from: n */
        public PorterDuffColorFilter m40839n(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m47892e(Integer.valueOf(m40837l(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: renamed from: q.s0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        Drawable m40840a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: renamed from: q.s0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        Drawable mo40685a(@NonNull C10195s0 c10195s0, @NonNull Context context, int i10);

        /* JADX INFO: renamed from: b */
        ColorStateList mo40686b(@NonNull Context context, int i10);

        /* JADX INFO: renamed from: c */
        boolean mo40687c(@NonNull Context context, int i10, @NonNull Drawable drawable);

        /* JADX INFO: renamed from: d */
        PorterDuff.Mode mo40688d(int i10);

        /* JADX INFO: renamed from: e */
        boolean mo40689e(@NonNull Context context, int i10, @NonNull Drawable drawable);
    }

    /* JADX INFO: renamed from: d */
    public static long m40814d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: f */
    public static PorterDuffColorFilter m40815f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m40817k(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized C10195s0 m40816g() {
        try {
            if (f38378i == null) {
                C10195s0 c10195s0 = new C10195s0();
                f38378i = c10195s0;
                m40818o(c10195s0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38378i;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized PorterDuffColorFilter m40817k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM40838m;
        a aVar = f38379j;
        porterDuffColorFilterM40838m = aVar.m40838m(i10, mode);
        if (porterDuffColorFilterM40838m == null) {
            porterDuffColorFilterM40838m = new PorterDuffColorFilter(i10, mode);
            aVar.m40839n(i10, mode, porterDuffColorFilterM40838m);
        }
        return porterDuffColorFilterM40838m;
    }

    /* JADX INFO: renamed from: o */
    public static void m40818o(@NonNull C10195s0 c10195s0) {
    }

    /* JADX INFO: renamed from: p */
    public static boolean m40819p(@NonNull Drawable drawable) {
        return (drawable instanceof C10233f) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: v */
    public static void m40820v(Drawable drawable, C10209z0 c10209z0, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = c10209z0.f38476d;
        if (z10 || c10209z0.f38475c) {
            drawable.setColorFilter(m40815f(z10 ? c10209z0.f38473a : null, c10209z0.f38475c ? c10209z0.f38474b : f38377h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m40821a(@NonNull Context context, long j10, @NonNull Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C12402g<WeakReference<Drawable.ConstantState>> c12402g = this.f38383d.get(context);
            if (c12402g == null) {
                c12402g = new C12402g<>();
                this.f38383d.put(context, c12402g);
            }
            c12402g.m47884k(j10, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m40822b(@NonNull Context context, int i10, @NonNull ColorStateList colorStateList) {
        if (this.f38380a == null) {
            this.f38380a = new WeakHashMap<>();
        }
        C12406k<ColorStateList> c12406k = this.f38380a.get(context);
        if (c12406k == null) {
            c12406k = new C12406k<>();
            this.f38380a.put(context, c12406k);
        }
        c12406k.m47909a(i10, colorStateList);
    }

    /* JADX INFO: renamed from: c */
    public final void m40823c(@NonNull Context context) {
        if (this.f38385f) {
            return;
        }
        this.f38385f = true;
        Drawable drawableM40826i = m40826i(context, C7727a.f29380a);
        if (drawableM40826i == null || !m40819p(drawableM40826i)) {
            this.f38385f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m40824e(@NonNull Context context, int i10) {
        if (this.f38384e == null) {
            this.f38384e = new TypedValue();
        }
        TypedValue typedValue = this.f38384e;
        context.getResources().getValue(i10, typedValue, true);
        long jM40814d = m40814d(typedValue);
        Drawable drawableM40825h = m40825h(context, jM40814d);
        if (drawableM40825h != null) {
            return drawableM40825h;
        }
        c cVar = this.f38386g;
        Drawable drawableMo40685a = cVar == null ? null : cVar.mo40685a(this, context, i10);
        if (drawableMo40685a != null) {
            drawableMo40685a.setChangingConfigurations(typedValue.changingConfigurations);
            m40821a(context, jM40814d, drawableMo40685a);
        }
        return drawableMo40685a;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Drawable m40825h(@NonNull Context context, long j10) {
        C12402g<WeakReference<Drawable.ConstantState>> c12402g = this.f38383d.get(context);
        if (c12402g == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceM47881e = c12402g.m47881e(j10);
        if (weakReferenceM47881e != null) {
            Drawable.ConstantState constantState = weakReferenceM47881e.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c12402g.m47885l(j10);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public synchronized Drawable m40826i(@NonNull Context context, int i10) {
        return m40827j(context, i10, false);
    }

    /* JADX INFO: renamed from: j */
    public synchronized Drawable m40827j(@NonNull Context context, int i10, boolean z10) {
        Drawable drawableM40831q;
        try {
            m40823c(context);
            drawableM40831q = m40831q(context, i10);
            if (drawableM40831q == null) {
                drawableM40831q = m40824e(context, i10);
            }
            if (drawableM40831q == null) {
                drawableM40831q = C7418b.m30986f(context, i10);
            }
            if (drawableM40831q != null) {
                drawableM40831q = m40835u(context, i10, z10, drawableM40831q);
            }
            if (drawableM40831q != null) {
                C10181l0.m40705b(drawableM40831q);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableM40831q;
    }

    /* JADX INFO: renamed from: l */
    public synchronized ColorStateList m40828l(@NonNull Context context, int i10) {
        ColorStateList colorStateListM40829m;
        colorStateListM40829m = m40829m(context, i10);
        if (colorStateListM40829m == null) {
            c cVar = this.f38386g;
            colorStateListM40829m = cVar == null ? null : cVar.mo40686b(context, i10);
            if (colorStateListM40829m != null) {
                m40822b(context, i10, colorStateListM40829m);
            }
        }
        return colorStateListM40829m;
    }

    /* JADX INFO: renamed from: m */
    public final ColorStateList m40829m(@NonNull Context context, int i10) {
        C12406k<ColorStateList> c12406k;
        WeakHashMap<Context, C12406k<ColorStateList>> weakHashMap = this.f38380a;
        if (weakHashMap == null || (c12406k = weakHashMap.get(context)) == null) {
            return null;
        }
        return c12406k.m47912e(i10);
    }

    /* JADX INFO: renamed from: n */
    public PorterDuff.Mode m40830n(int i10) {
        c cVar = this.f38386g;
        if (cVar == null) {
            return null;
        }
        return cVar.mo40688d(i10);
    }

    /* JADX INFO: renamed from: q */
    public final Drawable m40831q(@NonNull Context context, int i10) {
        int next;
        C12405j<String, b> c12405j = this.f38381b;
        if (c12405j == null || c12405j.isEmpty()) {
            return null;
        }
        C12406k<String> c12406k = this.f38382c;
        if (c12406k != null) {
            String strM47912e = c12406k.m47912e(i10);
            if ("appcompat_skip_skip".equals(strM47912e) || (strM47912e != null && this.f38381b.get(strM47912e) == null)) {
                return null;
            }
        } else {
            this.f38382c = new C12406k<>();
        }
        if (this.f38384e == null) {
            this.f38384e = new TypedValue();
        }
        TypedValue typedValue = this.f38384e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jM40814d = m40814d(typedValue);
        Drawable drawableM40825h = m40825h(context, jM40814d);
        if (drawableM40825h != null) {
            return drawableM40825h;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f38382c.m47909a(i10, name);
                b bVar = this.f38381b.get(name);
                if (bVar != null) {
                    drawableM40825h = bVar.m40840a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM40825h != null) {
                    drawableM40825h.setChangingConfigurations(typedValue.changingConfigurations);
                    m40821a(context, jM40814d, drawableM40825h);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableM40825h == null) {
            this.f38382c.m47909a(i10, "appcompat_skip_skip");
        }
        return drawableM40825h;
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m40832r(@NonNull Context context) {
        C12402g<WeakReference<Drawable.ConstantState>> c12402g = this.f38383d.get(context);
        if (c12402g != null) {
            c12402g.m47878a();
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized Drawable m40833s(@NonNull Context context, @NonNull C10169g1 c10169g1, int i10) {
        try {
            Drawable drawableM40831q = m40831q(context, i10);
            if (drawableM40831q == null) {
                drawableM40831q = c10169g1.m40847a(i10);
            }
            if (drawableM40831q == null) {
                return null;
            }
            return m40835u(context, i10, false, drawableM40831q);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m40834t(c cVar) {
        this.f38386g = cVar;
    }

    /* JADX INFO: renamed from: u */
    public final Drawable m40835u(@NonNull Context context, int i10, boolean z10, @NonNull Drawable drawable) {
        ColorStateList colorStateListM40828l = m40828l(context, i10);
        if (colorStateListM40828l != null) {
            Drawable drawableM40955r = C10220a.m40955r(drawable.mutate());
            C10220a.m40952o(drawableM40955r, colorStateListM40828l);
            PorterDuff.Mode modeM40830n = m40830n(i10);
            if (modeM40830n != null) {
                C10220a.m40953p(drawableM40955r, modeM40830n);
            }
            return drawableM40955r;
        }
        c cVar = this.f38386g;
        if ((cVar == null || !cVar.mo40689e(context, i10, drawable)) && !m40836w(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: w */
    public boolean m40836w(@NonNull Context context, int i10, @NonNull Drawable drawable) {
        c cVar = this.f38386g;
        return cVar != null && cVar.mo40687c(context, i10, drawable);
    }
}
