package p212j7;

import java.util.List;
import p454t7.C11194c;
import p454t7.C11201j;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6736b extends AbstractC6741g<Integer> {
    public C6736b(List<C11670a<Integer>> list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public int m28625r() {
        return m28626s(m28604b(), m28606d());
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
    public int m28626s(C11670a<Integer> c11670a, float f10) {
        float f11;
        Float f12;
        if (c11670a.f42776b == null || c11670a.f42777c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C11672c<A> c11672c = this.f26041e;
        if (c11672c == 0 || (f12 = c11670a.f42782h) == null) {
            f11 = f10;
        } else {
            f11 = f10;
            Integer num = (Integer) c11672c.m45248b(c11670a.f42781g, f12.floatValue(), c11670a.f42776b, c11670a.f42777c, f11, m28607e(), m28608f());
            if (num != null) {
                return num.intValue();
            }
        }
        return C11194c.m44052c(C11201j.m44087b(f11, 0.0f, 1.0f), c11670a.f42776b.intValue(), c11670a.f42777c.intValue());
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer mo28611i(C11670a<Integer> c11670a, float f10) {
        return Integer.valueOf(m28626s(c11670a, f10));
    }
}
