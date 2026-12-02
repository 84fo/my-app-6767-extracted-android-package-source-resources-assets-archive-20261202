package p212j7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.j */
/* JADX INFO: loaded from: classes3.dex */
public class C6744j extends AbstractC6741g<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f26067i;

    /* JADX INFO: renamed from: j */
    public final float[] f26068j;

    /* JADX INFO: renamed from: k */
    public final float[] f26069k;

    /* JADX INFO: renamed from: l */
    public final PathMeasure f26070l;

    /* JADX INFO: renamed from: m */
    public C6743i f26071m;

    public C6744j(List<? extends C11670a<PointF>> list) {
        super(list);
        this.f26067i = new PointF();
        this.f26068j = new float[2];
        this.f26069k = new float[2];
        this.f26070l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo28611i(C11670a<PointF> c11670a, float f10) {
        float f11;
        C6743i c6743i = (C6743i) c11670a;
        Path pathM28645k = c6743i.m28645k();
        C11672c<A> c11672c = this.f26041e;
        if (c11672c == 0 || c11670a.f42782h == null) {
            f11 = f10;
        } else {
            f11 = f10;
            PointF pointF = (PointF) c11672c.m45248b(c6743i.f42781g, c6743i.f42782h.floatValue(), (PointF) c6743i.f42776b, (PointF) c6743i.f42777c, m28607e(), f11, m28608f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathM28645k == null) {
            return c11670a.f42776b;
        }
        if (this.f26071m != c6743i) {
            this.f26070l.setPath(pathM28645k, false);
            this.f26071m = c6743i;
        }
        float length = this.f26070l.getLength();
        float f12 = f11 * length;
        this.f26070l.getPosTan(f12, this.f26068j, this.f26069k);
        PointF pointF2 = this.f26067i;
        float[] fArr = this.f26068j;
        pointF2.set(fArr[0], fArr[1]);
        if (f12 < 0.0f) {
            PointF pointF3 = this.f26067i;
            float[] fArr2 = this.f26069k;
            pointF3.offset(fArr2[0] * f12, fArr2[1] * f12);
        } else if (f12 > length) {
            PointF pointF4 = this.f26067i;
            float[] fArr3 = this.f26069k;
            float f13 = f12 - length;
            pointF4.offset(fArr3[0] * f13, fArr3[1] * f13);
        }
        return this.f26067i;
    }
}
