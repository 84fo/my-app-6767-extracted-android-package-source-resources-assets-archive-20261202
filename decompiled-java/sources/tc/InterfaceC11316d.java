package tc;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;
import cd.C1532a;

/* JADX INFO: renamed from: tc.d */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC11316d {

    /* JADX INFO: renamed from: tc.d$b */
    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b */
        public static final TypeEvaluator<e> f41693b = new b();

        /* JADX INFO: renamed from: a */
        public final e f41694a = new e();

        @Override // android.animation.TypeEvaluator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f10, @NonNull e eVar, @NonNull e eVar2) {
            this.f41694a.m44307a(C1532a.m8251c(eVar.f41697a, eVar2.f41697a, f10), C1532a.m8251c(eVar.f41698b, eVar2.f41698b, f10), C1532a.m8251c(eVar.f41699c, eVar2.f41699c, f10));
            return this.f41694a;
        }
    }

    /* JADX INFO: renamed from: tc.d$c */
    public static class c extends Property<InterfaceC11316d, e> {

        /* JADX INFO: renamed from: a */
        public static final Property<InterfaceC11316d, e> f41695a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(@NonNull InterfaceC11316d interfaceC11316d) {
            return interfaceC11316d.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull InterfaceC11316d interfaceC11316d, e eVar) {
            interfaceC11316d.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: renamed from: tc.d$d */
    public static class d extends Property<InterfaceC11316d, Integer> {

        /* JADX INFO: renamed from: a */
        public static final Property<InterfaceC11316d, Integer> f41696a = new d("circularRevealScrimColor");

        public d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(@NonNull InterfaceC11316d interfaceC11316d) {
            return Integer.valueOf(interfaceC11316d.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull InterfaceC11316d interfaceC11316d, @NonNull Integer num) {
            interfaceC11316d.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: tc.d$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public float f41697a;

        /* JADX INFO: renamed from: b */
        public float f41698b;

        /* JADX INFO: renamed from: c */
        public float f41699c;

        /* JADX INFO: renamed from: a */
        public void m44307a(float f10, float f11, float f12) {
            this.f41697a = f10;
            this.f41698b = f11;
            this.f41699c = f12;
        }

        public e() {
        }

        public e(float f10, float f11, float f12) {
            this.f41697a = f10;
            this.f41698b = f11;
            this.f41699c = f12;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo44300a();

    /* JADX INFO: renamed from: b */
    void mo44301b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(e eVar);
}
