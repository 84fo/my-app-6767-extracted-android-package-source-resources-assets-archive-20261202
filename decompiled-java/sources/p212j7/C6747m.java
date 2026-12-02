package p212j7;

import android.graphics.Path;
import java.util.List;
import p191i7.InterfaceC6446s;
import p327o7.C9115o;
import p454t7.C11201j;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.m */
/* JADX INFO: loaded from: classes3.dex */
public class C6747m extends AbstractC6735a<C9115o, Path> {

    /* JADX INFO: renamed from: i */
    public final C9115o f26074i;

    /* JADX INFO: renamed from: j */
    public final Path f26075j;

    /* JADX INFO: renamed from: k */
    public Path f26076k;

    /* JADX INFO: renamed from: l */
    public Path f26077l;

    /* JADX INFO: renamed from: m */
    public List<InterfaceC6446s> f26078m;

    public C6747m(List<C11670a<C9115o>> list) {
        super(list);
        this.f26074i = new C9115o();
        this.f26075j = new Path();
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: p */
    public boolean mo28618p() {
        List<InterfaceC6446s> list = this.f26078m;
        return (list == null || list.isEmpty()) ? false : true;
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
    public Path mo28611i(C11670a<C9115o> c11670a, float f10) {
        C9115o c9115o = c11670a.f42776b;
        C9115o c9115o2 = c11670a.f42777c;
        this.f26074i.m37355c(c9115o, c9115o2 == null ? c9115o : c9115o2, f10);
        C9115o c9115oMo27583f = this.f26074i;
        List<InterfaceC6446s> list = this.f26078m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c9115oMo27583f = this.f26078m.get(size).mo27583f(c9115oMo27583f);
            }
        }
        C11201j.m44093h(c9115oMo27583f, this.f26075j);
        if (this.f26041e == null) {
            return this.f26075j;
        }
        if (this.f26076k == null) {
            this.f26076k = new Path();
            this.f26077l = new Path();
        }
        C11201j.m44093h(c9115o, this.f26076k);
        if (c9115o2 != null) {
            C11201j.m44093h(c9115o2, this.f26077l);
        }
        C11672c<A> c11672c = this.f26041e;
        float f11 = c11670a.f42781g;
        float fFloatValue = c11670a.f42782h.floatValue();
        Path path = this.f26076k;
        return (Path) c11672c.m45248b(f11, fFloatValue, path, c9115o2 == null ? path : this.f26077l, f10, m28607e(), m28608f());
    }

    /* JADX INFO: renamed from: s */
    public void m28651s(List<InterfaceC6446s> list) {
        this.f26078m = list;
    }
}
