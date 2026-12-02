package p212j7;

import java.util.List;
import p454t7.C11201j;
import p472u7.C11670a;
import p472u7.C11672c;
import p472u7.C11673d;

/* JADX INFO: renamed from: j7.l */
/* JADX INFO: loaded from: classes3.dex */
public class C6746l extends AbstractC6741g<C11673d> {

    /* JADX INFO: renamed from: i */
    public final C11673d f26073i;

    public C6746l(List<C11670a<C11673d>> list) {
        super(list);
        this.f26073i = new C11673d();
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
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C11673d mo28611i(C11670a<C11673d> c11670a, float f10) {
        C11673d c11673d;
        float f11;
        C11673d c11673d2 = c11670a.f42776b;
        if (c11673d2 == null || (c11673d = c11670a.f42777c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C11673d c11673d3 = c11673d2;
        C11673d c11673d4 = c11673d;
        C11672c<A> c11672c = this.f26041e;
        if (c11672c != 0) {
            f11 = f10;
            C11673d c11673d5 = (C11673d) c11672c.m45248b(c11670a.f42781g, c11670a.f42782h.floatValue(), c11673d3, c11673d4, f11, m28607e(), m28608f());
            if (c11673d5 != null) {
                return c11673d5;
            }
        } else {
            f11 = f10;
        }
        this.f26073i.m45253d(C11201j.m44094i(c11673d3.m45251b(), c11673d4.m45251b(), f11), C11201j.m44094i(c11673d3.m45252c(), c11673d4.m45252c(), f11));
        return this.f26073i;
    }
}
