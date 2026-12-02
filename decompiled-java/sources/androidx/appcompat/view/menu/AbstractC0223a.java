package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0223a implements InterfaceC0231i {

    /* JADX INFO: renamed from: a */
    public Context f858a;

    /* JADX INFO: renamed from: b */
    public Context f859b;

    /* JADX INFO: renamed from: c */
    public C0227e f860c;

    /* JADX INFO: renamed from: d */
    public LayoutInflater f861d;

    /* JADX INFO: renamed from: e */
    public LayoutInflater f862e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0231i.a f863f;

    /* JADX INFO: renamed from: g */
    public int f864g;

    /* JADX INFO: renamed from: h */
    public int f865h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0232j f866i;

    /* JADX INFO: renamed from: j */
    public int f867j;

    public AbstractC0223a(Context context, int i10, int i11) {
        this.f858a = context;
        this.f861d = LayoutInflater.from(context);
        this.f864g = i10;
        this.f865h = i11;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: b */
    public void mo820b(C0227e c0227e, boolean z10) {
        InterfaceC0231i.a aVar = this.f863f;
        if (aVar != null) {
            aVar.mo926b(c0227e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: c */
    public boolean mo821c(C0227e c0227e, C0229g c0229g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: d */
    public void mo822d(InterfaceC0231i.a aVar) {
        this.f863f = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: e */
    public boolean mo823e(SubMenuC0234l subMenuC0234l) {
        InterfaceC0231i.a aVar = this.f863f;
        C0227e c0227e = subMenuC0234l;
        if (aVar == null) {
            return false;
        }
        if (subMenuC0234l == null) {
            c0227e = this.f860c;
        }
        return aVar.mo927c(c0227e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: f */
    public void mo824f(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f866i;
        if (viewGroup == null) {
            return;
        }
        C0227e c0227e = this.f860c;
        int i10 = 0;
        if (c0227e != null) {
            c0227e.m914r();
            ArrayList<C0229g> arrayListM871E = this.f860c.m871E();
            int size = arrayListM871E.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                C0229g c0229g = arrayListM871E.get(i12);
                if (mo835r(i11, c0229g)) {
                    View childAt = viewGroup.getChildAt(i11);
                    C0229g itemData = childAt instanceof InterfaceC0232j.a ? ((InterfaceC0232j.a) childAt).getItemData() : null;
                    View viewMo832o = mo832o(c0229g, childAt, viewGroup);
                    if (c0229g != itemData) {
                        viewMo832o.setPressed(false);
                        viewMo832o.jumpDrawablesToCurrentState();
                    }
                    if (viewMo832o != childAt) {
                        m827j(viewMo832o, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!mo830m(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: h */
    public boolean mo825h(C0227e c0227e, C0229g c0229g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: i */
    public void mo826i(Context context, C0227e c0227e) {
        this.f859b = context;
        this.f862e = LayoutInflater.from(context);
        this.f860c = c0227e;
    }

    /* JADX INFO: renamed from: j */
    public void m827j(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f866i).addView(view, i10);
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo828k(C0229g c0229g, InterfaceC0232j.a aVar);

    /* JADX INFO: renamed from: l */
    public InterfaceC0232j.a m829l(ViewGroup viewGroup) {
        return (InterfaceC0232j.a) this.f861d.inflate(this.f865h, viewGroup, false);
    }

    /* JADX INFO: renamed from: m */
    public boolean mo830m(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC0231i.a m831n() {
        return this.f863f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public View mo832o(C0229g c0229g, View view, ViewGroup viewGroup) {
        InterfaceC0232j.a aVarM829l = view instanceof InterfaceC0232j.a ? (InterfaceC0232j.a) view : m829l(viewGroup);
        mo828k(c0229g, aVarM829l);
        return (View) aVarM829l;
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC0232j mo833p(ViewGroup viewGroup) {
        if (this.f866i == null) {
            InterfaceC0232j interfaceC0232j = (InterfaceC0232j) this.f861d.inflate(this.f864g, viewGroup, false);
            this.f866i = interfaceC0232j;
            interfaceC0232j.mo812a(this.f860c);
            mo824f(true);
        }
        return this.f866i;
    }

    /* JADX INFO: renamed from: q */
    public void m834q(int i10) {
        this.f867j = i10;
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo835r(int i10, C0229g c0229g);
}
