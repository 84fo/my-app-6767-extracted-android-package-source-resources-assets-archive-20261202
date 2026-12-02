package p212j7;

import java.util.List;
import p454t7.C11201j;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6740f extends AbstractC6741g<Integer> {
    public C6740f(List<C11670a<Integer>> list) {
        super(list);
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
    /* JADX INFO: renamed from: r */
    public int m28639r(C11670a<Integer> c11670a, float f10) {
        float f11;
        if (c11670a.f42776b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iM45238h = c11670a.f42777c == null ? c11670a.m45238h() : c11670a.m45235e();
        C11672c<A> c11672c = this.f26041e;
        if (c11672c != 0) {
            f11 = f10;
            Integer num = (Integer) c11672c.m45248b(c11670a.f42781g, c11670a.f42782h.floatValue(), c11670a.f42776b, Integer.valueOf(iM45238h), f11, m28607e(), m28608f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f11 = f10;
        }
        return C11201j.m44095j(c11670a.m45238h(), iM45238h, f11);
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer mo28611i(C11670a<Integer> c11670a, float f10) {
        return Integer.valueOf(m28639r(c11670a, f10));
    }
}
