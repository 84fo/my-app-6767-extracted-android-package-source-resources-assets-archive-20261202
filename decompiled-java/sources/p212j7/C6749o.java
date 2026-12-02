package p212j7;

import java.util.List;
import p289m7.C7891b;
import p472u7.C11670a;
import p472u7.C11671b;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.o */
/* JADX INFO: loaded from: classes3.dex */
public class C6749o extends AbstractC6741g<C7891b> {

    /* JADX INFO: renamed from: j7.o$a */
    public class a extends C11672c<C7891b> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11671b f26085d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C11672c f26086e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C7891b f26087f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C6749o f26088g;

        public a(C6749o c6749o, C11671b c11671b, C11672c c11672c, C7891b c7891b) {
            this.f26085d = c11671b;
            this.f26086e = c11672c;
            this.f26087f = c7891b;
            this.f26088g = c6749o;
        }

        @Override // p472u7.C11672c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C7891b mo9159a(C11671b<C7891b> c11671b) {
            this.f26085d.m45247h(c11671b.m45245f(), c11671b.m45240a(), c11671b.m45246g().f29846a, c11671b.m45241b().f29846a, c11671b.m45243d(), c11671b.m45242c(), c11671b.m45244e());
            String str = (String) this.f26086e.mo9159a(this.f26085d);
            C7891b c7891bM45241b = c11671b.m45242c() == 1.0f ? c11671b.m45241b() : c11671b.m45246g();
            this.f26087f.m32378a(str, c7891bM45241b.f29847b, c7891bM45241b.f29848c, c7891bM45241b.f29849d, c7891bM45241b.f29850e, c7891bM45241b.f29851f, c7891bM45241b.f29852g, c7891bM45241b.f29853h, c7891bM45241b.f29854i, c7891bM45241b.f29855j, c7891bM45241b.f29856k, c7891bM45241b.f29857l, c7891bM45241b.f29858m);
            return this.f26087f;
        }
    }

    public C6749o(List<C11670a<C7891b>> list) {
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
    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C7891b mo28611i(C11670a<C7891b> c11670a, float f10) {
        C7891b c7891b;
        C11672c<A> c11672c = this.f26041e;
        if (c11672c == 0) {
            return (f10 != 1.0f || (c7891b = c11670a.f42777c) == null) ? c11670a.f42776b : c7891b;
        }
        float f11 = c11670a.f42781g;
        Float f12 = c11670a.f42782h;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        C7891b c7891b2 = c11670a.f42776b;
        C7891b c7891b3 = c7891b2;
        C7891b c7891b4 = c11670a.f42777c;
        return (C7891b) c11672c.m45248b(f11, fFloatValue, c7891b3, c7891b4 == null ? c7891b2 : c7891b4, f10, m28606d(), m28608f());
    }

    /* JADX INFO: renamed from: s */
    public void m28657s(C11672c<String> c11672c) {
        super.m28617o(new a(this, new C11671b(), c11672c, new C7891b()));
    }
}
