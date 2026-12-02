package p377q5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p299n2.C8591h;
import p299n2.C8594k;
import p374q2.C10220a;
import p519w1.C12396a;

/* JADX INFO: renamed from: q5.c */
/* JADX INFO: loaded from: classes.dex */
public class C10230c extends AbstractC10232e implements Animatable {

    /* JADX INFO: renamed from: b */
    public c f38569b;

    /* JADX INFO: renamed from: c */
    public Context f38570c;

    /* JADX INFO: renamed from: d */
    public ArgbEvaluator f38571d;

    /* JADX INFO: renamed from: e */
    public d f38572e;

    /* JADX INFO: renamed from: f */
    public Animator.AnimatorListener f38573f;

    /* JADX INFO: renamed from: g */
    public ArrayList<AbstractC10229b> f38574g;

    /* JADX INFO: renamed from: h */
    public final Drawable.Callback f38575h;

    /* JADX INFO: renamed from: q5.c$a */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C10230c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            C10230c.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C10230c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: q5.c$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(C10230c.this.f38574g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC10229b) arrayList.get(i10)).mo12747b(C10230c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(C10230c.this.f38574g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC10229b) arrayList.get(i10)).mo12748c(C10230c.this);
            }
        }
    }

    /* JADX INFO: renamed from: q5.c$c */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public int f38578a;

        /* JADX INFO: renamed from: b */
        public C10233f f38579b;

        /* JADX INFO: renamed from: c */
        public AnimatorSet f38580c;

        /* JADX INFO: renamed from: d */
        public ArrayList<Animator> f38581d;

        /* JADX INFO: renamed from: e */
        public C12396a<Animator, String> f38582e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f38578a = cVar.f38578a;
                C10233f c10233f = cVar.f38579b;
                if (c10233f != null) {
                    Drawable.ConstantState constantState = c10233f.getConstantState();
                    if (resources != null) {
                        this.f38579b = (C10233f) constantState.newDrawable(resources);
                    } else {
                        this.f38579b = (C10233f) constantState.newDrawable();
                    }
                    C10233f c10233f2 = (C10233f) this.f38579b.mutate();
                    this.f38579b = c10233f2;
                    c10233f2.setCallback(callback);
                    this.f38579b.setBounds(cVar.f38579b.getBounds());
                    this.f38579b.m40996g(false);
                }
                ArrayList<Animator> arrayList = cVar.f38581d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f38581d = new ArrayList<>(size);
                    this.f38582e = new C12396a<>(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = cVar.f38581d.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = cVar.f38582e.get(animator);
                        animatorClone.setTarget(this.f38579b.m40993c(str));
                        this.f38581d.add(animatorClone);
                        this.f38582e.put(animatorClone, str);
                    }
                    m40988a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m40988a() {
            if (this.f38580c == null) {
                this.f38580c = new AnimatorSet();
            }
            this.f38580c.playTogether(this.f38581d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38578a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public C10230c() {
        this(null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C10230c m40981a(@NonNull Context context, int i10) {
        C10230c c10230c = new C10230c(context);
        Drawable drawableM35376e = C8591h.m35376e(context.getResources(), i10, context.getTheme());
        c10230c.f38584a = drawableM35376e;
        drawableM35376e.setCallback(c10230c.f38575h);
        c10230c.f38572e = new d(c10230c.f38584a.getConstantState());
        return c10230c;
    }

    /* JADX INFO: renamed from: c */
    public static void m40982c(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull AbstractC10229b abstractC10229b) {
        animatedVectorDrawable.registerAnimationCallback(abstractC10229b.m40980a());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m40983g(AnimatedVectorDrawable animatedVectorDrawable, AbstractC10229b abstractC10229b) {
        return animatedVectorDrawable.unregisterAnimationCallback(abstractC10229b.m40980a());
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40938a(drawable, theme);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40984b(@NonNull AbstractC10229b abstractC10229b) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            m40982c((AnimatedVectorDrawable) drawable, abstractC10229b);
            return;
        }
        if (abstractC10229b == null) {
            return;
        }
        if (this.f38574g == null) {
            this.f38574g = new ArrayList<>();
        }
        if (this.f38574g.contains(abstractC10229b)) {
            return;
        }
        this.f38574g.add(abstractC10229b);
        if (this.f38573f == null) {
            this.f38573f = new b();
        }
        this.f38569b.f38580c.addListener(this.f38573f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            return C10220a.m40939b(drawable);
        }
        return false;
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public final void m40985d() {
        Animator.AnimatorListener animatorListener = this.f38573f;
        if (animatorListener != null) {
            this.f38569b.f38580c.removeListener(animatorListener);
            this.f38573f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f38569b.f38579b.draw(canvas);
        if (this.f38569b.f38580c.isStarted()) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m40986e(String str, Animator animator) {
        animator.setTarget(this.f38569b.f38579b.m40993c(str));
        c cVar = this.f38569b;
        if (cVar.f38581d == null) {
            cVar.f38581d = new ArrayList<>();
            this.f38569b.f38582e = new C12396a<>();
        }
        this.f38569b.f38581d.add(animator);
        this.f38569b.f38582e.put(animator, str);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40987f(@NonNull AbstractC10229b abstractC10229b) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            m40983g((AnimatedVectorDrawable) drawable, abstractC10229b);
        }
        ArrayList<AbstractC10229b> arrayList = this.f38574g;
        if (arrayList == null || abstractC10229b == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(abstractC10229b);
        if (this.f38574g.size() == 0) {
            m40985d();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f38584a;
        return drawable != null ? C10220a.m40941d(drawable) : this.f38569b.f38579b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f38569b.f38578a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f38584a;
        return drawable != null ? C10220a.m40942e(drawable) : this.f38569b.f38579b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f38584a != null) {
            return new d(this.f38584a.getConstantState());
        }
        return null;
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f38569b.f38579b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f38569b.f38579b.getIntrinsicWidth();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.getOpacity() : this.f38569b.f38579b.getOpacity();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40944g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM35407i = C8594k.m35407i(resources, theme, attributeSet, C10228a.f38559e);
                    int resourceId = typedArrayM35407i.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C10233f c10233fM40991b = C10233f.m40991b(resources, resourceId, theme);
                        c10233fM40991b.m40996g(false);
                        c10233fM40991b.setCallback(this.f38575h);
                        C10233f c10233f = this.f38569b.f38579b;
                        if (c10233f != null) {
                            c10233f.setCallback(null);
                        }
                        this.f38569b.f38579b = c10233fM40991b;
                    }
                    typedArrayM35407i.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C10228a.f38560f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f38570c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m40986e(string, C10231d.m40989a(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f38569b.m40988a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f38584a;
        return drawable != null ? C10220a.m40945h(drawable) : this.f38569b.f38579b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f38584a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f38569b.f38580c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.isStateful() : this.f38569b.f38579b.isStateful();
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f38569b.f38579b.setBounds(rect);
        }
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.setLevel(i10) : this.f38569b.f38579b.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f38584a;
        return drawable != null ? drawable.setState(iArr) : this.f38569b.f38579b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f38569b.f38579b.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40947j(drawable, z10);
        } else {
            this.f38569b.f38579b.setAutoMirrored(z10);
        }
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // p377q5.AbstractC10232e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40951n(drawable, i10);
        } else {
            this.f38569b.f38579b.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40952o(drawable, colorStateList);
        } else {
            this.f38569b.f38579b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            C10220a.m40953p(drawable, mode);
        } else {
            this.f38569b.f38579b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f38569b.f38579b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f38569b.f38580c.isStarted()) {
                return;
            }
            this.f38569b.f38580c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f38569b.f38580c.end();
        }
    }

    public C10230c(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f38584a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f38569b.f38579b.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: renamed from: q5.c$d */
    public static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final Drawable.ConstantState f38583a;

        public d(Drawable.ConstantState constantState) {
            this.f38583a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f38583a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f38583a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C10230c c10230c = new C10230c();
            Drawable drawableNewDrawable = this.f38583a.newDrawable();
            c10230c.f38584a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c10230c.f38575h);
            return c10230c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C10230c c10230c = new C10230c();
            Drawable drawableNewDrawable = this.f38583a.newDrawable(resources);
            c10230c.f38584a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c10230c.f38575h);
            return c10230c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C10230c c10230c = new C10230c();
            Drawable drawableNewDrawable = this.f38583a.newDrawable(resources, theme);
            c10230c.f38584a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c10230c.f38575h);
            return c10230c;
        }
    }

    public C10230c(Context context, c cVar, Resources resources) {
        this.f38571d = null;
        this.f38573f = null;
        this.f38574g = null;
        a aVar = new a();
        this.f38575h = aVar;
        this.f38570c = context;
        if (cVar != null) {
            this.f38569b = cVar;
        } else {
            this.f38569b = new c(context, cVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
