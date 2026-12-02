package p212j7;

import java.util.List;
import p454t7.C11201j;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6738d extends AbstractC6741g<Float> {
    public C6738d(List<C11670a<Float>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public float m28635r() {
        return m28636s(m28604b(), m28606d());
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
    /* JADX INFO: renamed from: s */
    public float m28636s(C11670a<Float> c11670a, float f10) {
        float f11;
        if (c11670a.f42776b == null || c11670a.f42777c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C11672c<A> c11672c = this.f26041e;
        if (c11672c != 0) {
            f11 = f10;
            Float f12 = (Float) c11672c.m45248b(c11670a.f42781g, c11670a.f42782h.floatValue(), c11670a.f42776b, c11670a.f42777c, f11, m28607e(), m28608f());
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        return C11201j.m44094i(c11670a.m45237g(), c11670a.m45234d(), f11);
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float mo28611i(C11670a<Float> c11670a, float f10) {
        return Float.valueOf(m28636s(c11670a, f10));
    }
}
