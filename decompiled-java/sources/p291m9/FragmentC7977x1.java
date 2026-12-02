package p291m9;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m9.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentC7977x1 extends Fragment implements InterfaceC7933j {

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f30039b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C7983z1 f30040a = new C7983z1();

    /* JADX INFO: renamed from: a */
    public static FragmentC7977x1 m32607a(Activity activity) {
        FragmentC7977x1 fragmentC7977x1;
        WeakHashMap weakHashMap = f30039b;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (fragmentC7977x1 = (FragmentC7977x1) weakReference.get()) != null) {
            return fragmentC7977x1;
        }
        try {
            FragmentC7977x1 fragmentC7977x2 = (FragmentC7977x1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (fragmentC7977x2 == null || fragmentC7977x2.isRemoving()) {
                fragmentC7977x2 = new FragmentC7977x1();
                activity.getFragmentManager().beginTransaction().add(fragmentC7977x2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(fragmentC7977x2));
            return fragmentC7977x2;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
        }
    }

    @Override // p291m9.InterfaceC7933j
    /* JADX INFO: renamed from: d */
    public final <T extends C7930i> T mo32424d(String str, Class<T> cls) {
        return (T) this.f30040a.m32616a(str, cls);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f30040a.m32625j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p291m9.InterfaceC7933j
    /* JADX INFO: renamed from: f */
    public final void mo32425f(String str, @NonNull C7930i c7930i) {
        this.f30040a.m32617b(str, c7930i);
    }

    @Override // p291m9.InterfaceC7933j
    /* JADX INFO: renamed from: g */
    public final Activity mo32426g() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f30040a.m32621f(i10, i11, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f30040a.m32618c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f30040a.m32624i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f30040a.m32620e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f30040a.m32622g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f30040a.m32619d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f30040a.m32623h();
    }
}
