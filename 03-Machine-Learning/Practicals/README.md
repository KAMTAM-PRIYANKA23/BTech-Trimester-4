<div align="center">

# Machine Learning Laboratory

**Data Exploration · Supervised Learning · Numerical Optimization**

[Portfolio](../../README.md) • [Machine Learning](../README.md)

</div>

---

## 🔬 Experiment Directory

| Experiment | Implementation | Technical Focus |
|---|---|---|
| [00 - Python Primer](./Python_Primer_Experiment0.ipynb) | Python foundations and introductory classifiers | Functions, collections, Logistic Regression, Decision Trees |
| [01 - EDA](./Experiemnt_1_EDA_Visualizations.ipynb) | Placement dataset visualization | Distributions and exploratory analysis |
| [02 - Dataset Exploration](./Experiment-2.ipynb) | Dataset inspection | Dimensions, attributes and data understanding |
| [03 - Linear Regression](./Experiment_3.ipynb) | Salary prediction | Batch and mini-batch gradient descent |
| [04 - Classification](./Experiment_4.ipynb) | Placement and academic tier prediction | Preprocessing pipelines and Logistic Regression |
| [05 - Logistic Regression](./Exp5_Logistic_Regression_Classification.ipynb) | Classification experiments | Imputation, scaling and categorical encoding |
| [06 - Regularization](./Exp6_Lasso_Ridge_ElasticNet_Regularization.ipynb) | Penalized Logistic Regression | L1, L2, Elastic Net and regularization strength |
| [07 - Ensemble Learning](./Exp7_Decision%20Tree%20%26%20Random%20Forest.ipynb) | Tree-based classification | Decision Trees and Random Forests |

## ⚙️ Implementation Highlights

| Technique | Purpose |
|---|---|
| Batch Gradient Descent | Update parameters using the complete training set |
| Mini-Batch Gradient Descent | Update parameters using smaller batches |
| StandardScaler | Standardize numerical feature scales |
| SimpleImputer | Handle missing numerical and categorical values |
| OneHotEncoder | Convert categorical features into numerical representations |
| Regularization | Penalize model complexity to control overfitting |

Experiment 03 implements gradient descent with NumPy and compares it with scikit-learn's LinearRegression. Experiment 06 applies regularization to classification rather than ordinary least-squares regression.

## 📂 Supporting Materials

- [Placement Prediction Dataset](./placement_predict_50k%20Dataset.csv)
- [Exploratory Data Analysis Report](./2520090001_EDA_Report.pdf)

## ▶️ Execution

```powershell
python -m pip install numpy pandas matplotlib seaborn scikit-learn jupyter
python -m notebook
```

Open the required notebook and update dataset paths where necessary.

## Evaluation Notes

Review target-related features for data leakage and ensure preprocessing is fitted only on training data. Saved outputs have not been independently reproduced.

---

[← Machine Learning](../README.md) • [Skill Exercises](../Skill-Exercises/)
