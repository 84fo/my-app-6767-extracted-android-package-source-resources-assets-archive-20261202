package p129fd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.NonNull;
import p217jc.C6842k;
import p299n2.C8591h;

/* JADX INFO: renamed from: fd.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5156d {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f20453a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f20454b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f20455c;

    /* JADX INFO: renamed from: d */
    public final String f20456d;

    /* JADX INFO: renamed from: e */
    public final int f20457e;

    /* JADX INFO: renamed from: f */
    public final int f20458f;

    /* JADX INFO: renamed from: g */
    public final boolean f20459g;

    /* JADX INFO: renamed from: h */
    public final float f20460h;

    /* JADX INFO: renamed from: i */
    public final float f20461i;

    /* JADX INFO: renamed from: j */
    public final float f20462j;

    /* JADX INFO: renamed from: k */
    public final boolean f20463k;

    /* JADX INFO: renamed from: l */
    public final float f20464l;

    /* JADX INFO: renamed from: m */
    public ColorStateList f20465m;

    /* JADX INFO: renamed from: n */
    public float f20466n;

    /* JADX INFO: renamed from: o */
    public final int f20467o;

    /* JADX INFO: renamed from: p */
    public boolean f20468p = false;

    /* JADX INFO: renamed from: q */
    public Typeface f20469q;

    /* JADX INFO: renamed from: fd.d$a */
    public class a extends C8591h.f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC5158f f20470a;

        public a(AbstractC5158f abstractC5158f) {
            this.f20470a = abstractC5158f;
        }

        @Override // p299n2.C8591h.f
        /* JADX INFO: renamed from: f */
        public void mo24079f(int i10) {
            C5156d.this.f20468p = true;
            this.f20470a.mo6573a(i10);
        }

        @Override // p299n2.C8591h.f
        /* JADX INFO: renamed from: g */
        public void mo24080g(@NonNull Typeface typeface) {
            C5156d c5156d = C5156d.this;
            c5156d.f20469q = Typeface.create(typeface, c5156d.f20457e);
            C5156d.this.f20468p = true;
            this.f20470a.mo6574b(C5156d.this.f20469q, false);
        }
    }

    /* JADX INFO: renamed from: fd.d$b */
    public class b extends AbstractC5158f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f20472a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextPaint f20473b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC5158f f20474c;

        public b(Context context, TextPaint textPaint, AbstractC5158f abstractC5158f) {
            this.f20472a = context;
            this.f20473b = textPaint;
            this.f20474c = abstractC5158f;
        }

        @Override // p129fd.AbstractC5158f
        /* JADX INFO: renamed from: a */
        public void mo6573a(int i10) {
            this.f20474c.mo6573a(i10);
        }

        @Override // p129fd.AbstractC5158f
        /* JADX INFO: renamed from: b */
        public void mo6574b(@NonNull Typeface typeface, boolean z10) {
            C5156d.this.m24078p(this.f20472a, this.f20473b, typeface);
            this.f20474c.mo6574b(typeface, z10);
        }
    }

    public C5156d(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, C6842k.f26840f6);
        m24074l(typedArrayObtainStyledAttributes.getDimension(C6842k.f26849g6, 0.0f));
        m24073k(C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26876j6));
        this.f20453a = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26885k6);
        this.f20454b = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26894l6);
        this.f20457e = typedArrayObtainStyledAttributes.getInt(C6842k.f26867i6, 0);
        this.f20458f = typedArrayObtainStyledAttributes.getInt(C6842k.f26858h6, 1);
        int iM24059e = C5155c.m24059e(typedArrayObtainStyledAttributes, C6842k.f26948r6, C6842k.f26939q6);
        this.f20467o = typedArrayObtainStyledAttributes.getResourceId(iM24059e, 0);
        this.f20456d = typedArrayObtainStyledAttributes.getString(iM24059e);
        this.f20459g = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26957s6, false);
        this.f20455c = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26903m6);
        this.f20460h = typedArrayObtainStyledAttributes.getFloat(C6842k.f26912n6, 0.0f);
        this.f20461i = typedArrayObtainStyledAttributes.getFloat(C6842k.f26921o6, 0.0f);
        this.f20462j = typedArrayObtainStyledAttributes.getFloat(C6842k.f26930p6, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, C6842k.f26937q4);
        this.f20463k = typedArrayObtainStyledAttributes2.hasValue(C6842k.f26946r4);
        this.f20464l = typedArrayObtainStyledAttributes2.getFloat(C6842k.f26946r4, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: d */
    public final void m24066d() {
        String str;
        if (this.f20469q == null && (str = this.f20456d) != null) {
            this.f20469q = Typeface.create(str, this.f20457e);
        }
        if (this.f20469q == null) {
            int i10 = this.f20458f;
            if (i10 == 1) {
                this.f20469q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f20469q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f20469q = Typeface.DEFAULT;
            } else {
                this.f20469q = Typeface.MONOSPACE;
            }
            this.f20469q = Typeface.create(this.f20469q, this.f20457e);
        }
    }

    /* JADX INFO: renamed from: e */
    public Typeface m24067e() {
        m24066d();
        return this.f20469q;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public Typeface m24068f(@NonNull Context context) {
        if (this.f20468p) {
            return this.f20469q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM35379h = C8591h.m35379h(context, this.f20467o);
                this.f20469q = typefaceM35379h;
                if (typefaceM35379h != null) {
                    this.f20469q = Typeface.create(typefaceM35379h, this.f20457e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f20456d, e10);
            }
        }
        m24066d();
        this.f20468p = true;
        return this.f20469q;
    }

    /* JADX INFO: renamed from: g */
    public void m24069g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull AbstractC5158f abstractC5158f) {
        m24078p(context, textPaint, m24067e());
        m24070h(context, new b(context, textPaint, abstractC5158f));
    }

    /* JADX INFO: renamed from: h */
    public void m24070h(@NonNull Context context, @NonNull AbstractC5158f abstractC5158f) {
        if (m24075m(context)) {
            m24068f(context);
        } else {
            m24066d();
        }
        int i10 = this.f20467o;
        if (i10 == 0) {
            this.f20468p = true;
        }
        if (this.f20468p) {
            abstractC5158f.mo6574b(this.f20469q, true);
            return;
        }
        try {
            C8591h.m35381j(context, i10, new a(abstractC5158f), null);
        } catch (Resources.NotFoundException unused) {
            this.f20468p = true;
            abstractC5158f.mo6573a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f20456d, e10);
            this.f20468p = true;
            abstractC5158f.mo6573a(-3);
        }
    }

    /* JADX INFO: renamed from: i */
    public ColorStateList m24071i() {
        return this.f20465m;
    }

    /* JADX INFO: renamed from: j */
    public float m24072j() {
        return this.f20466n;
    }

    /* JADX INFO: renamed from: k */
    public void m24073k(ColorStateList colorStateList) {
        this.f20465m = colorStateList;
    }

    /* JADX INFO: renamed from: l */
    public void m24074l(float f10) {
        this.f20466n = f10;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m24075m(Context context) {
        if (C5157e.m24081a()) {
            return true;
        }
        int i10 = this.f20467o;
        return (i10 != 0 ? C8591h.m35374c(context, i10) : null) != null;
    }

    /* JADX INFO: renamed from: n */
    public void m24076n(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull AbstractC5158f abstractC5158f) {
        m24077o(context, textPaint, abstractC5158f);
        ColorStateList colorStateList = this.f20465m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f20462j;
        float f11 = this.f20460h;
        float f12 = this.f20461i;
        ColorStateList colorStateList2 = this.f20455c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: o */
    public void m24077o(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull AbstractC5158f abstractC5158f) {
        if (m24075m(context)) {
            m24078p(context, textPaint, m24068f(context));
        } else {
            m24069g(context, textPaint, abstractC5158f);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m24078p(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        Typeface typefaceM24083a = C5160h.m24083a(context, typeface);
        if (typefaceM24083a != null) {
            typeface = typefaceM24083a;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f20457e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f20466n);
        if (this.f20463k) {
            textPaint.setLetterSpacing(this.f20464l);
        }
    }
}
