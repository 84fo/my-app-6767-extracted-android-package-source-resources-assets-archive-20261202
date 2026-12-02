package p212j7;

import android.graphics.PointF;
import java.util.List;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.k */
/* JADX INFO: loaded from: classes3.dex */
public class C6745k extends AbstractC6741g<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f26072i;

    public C6745k(List<C11670a<PointF>> list) {
        super(list);
        this.f26072i = new PointF();
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo28611i(C11670a<PointF> c11670a, float f10) {
        return mo28612j(c11670a, f10, f10, f10);
    }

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
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo28612j(C11670a<PointF> c11670a, float f10, float f11, float f12) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = c11670a.f42776b;
        if (pointF3 == null || (pointF = c11670a.f42777c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        C11672c<A> c11672c = this.f26041e;
        if (c11672c != 0 && (pointF2 = (PointF) c11672c.m45248b(c11670a.f42781g, c11670a.f42782h.floatValue(), pointF4, pointF5, f10, m28607e(), m28608f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f26072i;
        float f13 = pointF4.x;
        float f14 = f13 + (f11 * (pointF5.x - f13));
        float f15 = pointF4.y;
        pointF6.set(f14, f15 + (f12 * (pointF5.y - f15)));
        return this.f26072i;
    }
}
