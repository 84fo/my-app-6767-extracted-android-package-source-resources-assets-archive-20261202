package p040c4;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0670c;
import p549x2.C12778g;

/* JADX INFO: renamed from: c4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1462f {

    /* JADX INFO: renamed from: a */
    public final b f6202a;

    /* JADX INFO: renamed from: c4.f$a */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public final TextView f6203a;

        /* JADX INFO: renamed from: b */
        public final C1460d f6204b;

        /* JADX INFO: renamed from: c */
        public boolean f6205c = true;

        public a(TextView textView) {
            this.f6203a = textView;
            this.f6204b = new C1460d(textView);
        }

        @Override // p040c4.C1462f.b
        @NonNull
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo8029a(@NonNull InputFilter[] inputFilterArr) {
            return !this.f6205c ? m8036h(inputFilterArr) : m8034f(inputFilterArr);
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: b */
        public boolean mo8030b() {
            return this.f6205c;
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: c */
        public void mo8031c(boolean z10) {
            if (z10) {
                m8040l();
            }
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: d */
        public void mo8032d(boolean z10) {
            this.f6205c = z10;
            m8040l();
            m8039k();
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: e */
        public TransformationMethod mo8033e(TransformationMethod transformationMethod) {
            return this.f6205c ? m8041m(transformationMethod) : m8038j(transformationMethod);
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public final InputFilter[] m8034f(@NonNull InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f6204b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f6204b;
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: g */
        public final SparseArray<InputFilter> m8035g(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof C1460d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        @NonNull
        /* JADX INFO: renamed from: h */
        public final InputFilter[] m8036h(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayM8035g = m8035g(inputFilterArr);
            if (sparseArrayM8035g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM8035g.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayM8035g.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: i */
        public void m8037i(boolean z10) {
            this.f6205c = z10;
        }

        /* JADX INFO: renamed from: j */
        public final TransformationMethod m8038j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C1464h ? ((C1464h) transformationMethod).m8047a() : transformationMethod;
        }

        /* JADX INFO: renamed from: k */
        public final void m8039k() {
            this.f6203a.setFilters(mo8029a(this.f6203a.getFilters()));
        }

        /* JADX INFO: renamed from: l */
        public void m8040l() {
            this.f6203a.setTransformationMethod(mo8033e(this.f6203a.getTransformationMethod()));
        }

        @NonNull
        /* JADX INFO: renamed from: m */
        public final TransformationMethod m8041m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C1464h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C1464h(transformationMethod);
        }
    }

    /* JADX INFO: renamed from: c4.f$b */
    public static class b {
        @NonNull
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo8029a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo8030b() {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo8031c(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void mo8032d(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public TransformationMethod mo8033e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: c4.f$c */
    public static class c extends b {

        /* JADX INFO: renamed from: a */
        public final a f6206a;

        public c(TextView textView) {
            this.f6206a = new a(textView);
        }

        @Override // p040c4.C1462f.b
        @NonNull
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo8029a(@NonNull InputFilter[] inputFilterArr) {
            return m8042f() ? inputFilterArr : this.f6206a.mo8029a(inputFilterArr);
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: b */
        public boolean mo8030b() {
            return this.f6206a.mo8030b();
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: c */
        public void mo8031c(boolean z10) {
            if (m8042f()) {
                return;
            }
            this.f6206a.mo8031c(z10);
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: d */
        public void mo8032d(boolean z10) {
            if (m8042f()) {
                this.f6206a.m8037i(z10);
            } else {
                this.f6206a.mo8032d(z10);
            }
        }

        @Override // p040c4.C1462f.b
        /* JADX INFO: renamed from: e */
        public TransformationMethod mo8033e(TransformationMethod transformationMethod) {
            return m8042f() ? transformationMethod : this.f6206a.mo8033e(transformationMethod);
        }

        /* JADX INFO: renamed from: f */
        public final boolean m8042f() {
            return !C0670c.m3514i();
        }
    }

    public C1462f(@NonNull TextView textView, boolean z10) {
        C12778g.m48588h(textView, "textView cannot be null");
        if (z10) {
            this.f6202a = new a(textView);
        } else {
            this.f6202a = new c(textView);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InputFilter[] m8024a(@NonNull InputFilter[] inputFilterArr) {
        return this.f6202a.mo8029a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m8025b() {
        return this.f6202a.mo8030b();
    }

    /* JADX INFO: renamed from: c */
    public void m8026c(boolean z10) {
        this.f6202a.mo8031c(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m8027d(boolean z10) {
        this.f6202a.mo8032d(z10);
    }

    /* JADX INFO: renamed from: e */
    public TransformationMethod m8028e(TransformationMethod transformationMethod) {
        return this.f6202a.mo8033e(transformationMethod);
    }
}
