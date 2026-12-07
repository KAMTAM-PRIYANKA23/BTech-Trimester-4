<div align="center">

# Breast Cancer Classification

**Supervised Learning · Ensemble Classification · Hyperparameter Optimization**

![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![Scikit-learn](https://img.shields.io/badge/Scikit--learn-F7931E?style=for-the-badge&logo=scikitlearn&logoColor=white)
![Jupyter](https://img.shields.io/badge/Jupyter-F37626?style=for-the-badge&logo=jupyter&logoColor=white)

[Portfolio](../../../README.md) • [Machine Learning](../../README.md) • [Projects](../README.md)

</div>

---

## 📖 Overview

A supervised machine learning project that distinguishes benign and malignant tumor observations using numerical diagnostic features. It compares individual decision trees with ensemble classifiers and evaluates the effect of hyperparameter tuning.

## 📊 Dataset Profile

| Attribute | Value |
|---|---:|
| Total observations | 569 |
| Diagnostic features | 30 |
| Benign observations | 357 |
| Malignant observations | 212 |
| Training samples | 455 |
| Testing samples | 114 |
| Stratified train-test split | 80:20 |
| Random state | 42 |

Features include radius, texture, perimeter, area, smoothness, compactness and concavity.

## 🏗️ Model Development Pipeline

```mermaid
flowchart TD
    A[Diagnostic Dataset] --> B[Cleaning and EDA]
    B --> C[Stratified Train-Test Split]
    C --> D[Decision Tree]
    C --> E[Random Forest]
    D --> F[GridSearchCV - 5 Folds]
    E --> F
    F --> G[Held-Out Test Evaluation]
    G --> H[Feature Importance]
```

## 🧠 Models and Optimization

| Model | Approach |
|---|---|
| Decision Tree | Hierarchical feature-based decision rules |
| Random Forest | Ensemble of randomized decision trees |
| Tuned Decision Tree | Cross-validated parameter selection |
| Tuned Random Forest | Cross-validated ensemble optimization |

## 📈 Experimental Results

Recorded test-set metrics from the saved notebook outputs:

| Model | Accuracy | Precision | Recall | F1 | ROC-AUC |
|---|---:|---:|---:|---:|---:|
| Decision Tree | 92.98% | 90.48% | 90.48% | 90.48% | 0.9246 |
| Random Forest | 96.49% | 100% | 90.48% | 95.00% | 0.9970 |
| Tuned Decision Tree | 96.49% | 100% | 90.48% | 95.00% | 0.9730 |
| **Tuned Random Forest** | **97.37%** | **100%** | **92.86%** | **96.30%** | **0.9974** |

The tuned Random Forest recorded the highest test accuracy but missed three malignant observations. Accuracy alone does not establish clinical reliability.

## ⚙️ Selected Random Forest Configuration

| Parameter | Value |
|---|---|
| n_estimators | 200 |
| max_depth | 5 |
| max_features | sqrt |
| min_samples_split | 2 |
| min_samples_leaf | 1 |
| class_weight | balanced |

Hyperparameters were selected using five-fold GridSearchCV on training data.

## 🔍 Feature Importance

| Feature | Model Importance |
|---|---:|
| perimeter_worst | 0.1544 |
| area_worst | 0.1400 |
| concave points_worst | 0.1063 |

These values describe model behavior, not causal or clinical significance.

## 📂 Project Files

| File | Purpose |
|---|---|
| [BreastCancer.ipynb](./BreastCancer.ipynb) | Model training, tuning and evaluation |
| [Breast_Cancer_EDA_Analysis.ipynb](./Breast_Cancer_EDA_Analysis.ipynb) | Exploratory data analysis |
| [ML_Abstract.pdf](./ML_Abstract.pdf) | Academic project abstract |

## ▶️ Running the Project

```powershell
python -m pip install numpy pandas matplotlib seaborn scikit-learn jupyter
python -m notebook
```

Open the EDA notebook followed by the classification notebook.

The original diagnostic CSV is not included, and its exact source remains unverified. Obtain the correct dataset and update the notebook paths before execution.

## 📌 Limitations

- Recorded results have not been independently reproduced.
- Evaluation uses a limited dataset and one held-out test split.
- No external clinical validation has been performed.

**Academic research and learning only — not intended for medical diagnosis.**

## 📚 References

[Decision Trees](https://scikit-learn.org/stable/modules/tree.html) · [Ensemble Methods](https://scikit-learn.org/stable/modules/ensemble.html) · [Scikit-learn](https://scikit-learn.org/stable/)

---

[← Projects](../README.md) • [Machine Learning](../../README.md)
