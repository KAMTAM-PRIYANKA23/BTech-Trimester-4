<div align="center">

# Breast Cancer Classification

**Supervised Machine Learning | Binary Classification**

![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![Scikit-learn](https://img.shields.io/badge/Scikit--learn-F7931E?style=for-the-badge&logo=scikitlearn&logoColor=white)
![Jupyter](https://img.shields.io/badge/Jupyter-F37626?style=for-the-badge&logo=jupyter&logoColor=white)

[Portfolio Home](../../../README.md) •
[Machine Learning](../../README.md) •
[Projects](../README.md)

</div>

---

## Overview

A supervised machine learning project exploring the classification
of breast tumors as benign or malignant using diagnostic features.

The project combines exploratory data analysis, classification,
hyperparameter tuning and model evaluation to study the predictive
performance of Decision Tree and Random Forest classifiers.

## Problem Statement

Given numerical features describing breast cell nuclei, develop
and evaluate machine learning models that distinguish between
benign and malignant observations.

## Dataset Overview

| Attribute | Description |
|---|---|
| Observations | 569 |
| Diagnostic features | 30 |
| Benign observations | 357 |
| Malignant observations | 212 |
| Classification type | Binary |
| Training samples | 455 |
| Testing samples | 114 |
| Train-test split | 80:20 |
| Random state | 42 |

The diagnostic features include radius, texture, perimeter, area,
smoothness, compactness, concavity and related measurements.

The original diagnostic CSV is not included in the repository.
Its exact source remains unverified.

## Machine Learning Workflow

    Diagnostic Dataset
           |
           v
    Data Cleaning and Exploration
           |
           v
    Feature Analysis and Visualization
           |
           v
    Stratified Train-Test Split
           |
           +-----------------------+
           |                       |
           v                       v
    Decision Tree            Random Forest
           |                       |
           +-----------+-----------+
                       |
                       v
            Hyperparameter Tuning
            GridSearchCV - 5 Folds
                       |
                       v
               Model Evaluation
                       |
                       v
          Feature Importance Analysis

## Exploratory Data Analysis

- Dataset structure and descriptive statistics
- Missing-value and duplicate inspection
- Target class distribution
- Feature distributions and boxplots
- Correlation heatmaps
- Relationships between diagnostic features and target classes

## Models Implemented

| Model | Approach |
|---|---|
| Decision Tree | Classification using hierarchical decision rules |
| Random Forest | Ensemble classification using multiple decision trees |
| Tuned Decision Tree | Hyperparameter optimization using GridSearchCV |
| Tuned Random Forest | Cross-validated ensemble optimization |

## Experimental Results

The following values are taken from the saved notebook outputs.

| Model | Accuracy | Precision | Recall | F1-Score | ROC-AUC |
|---|---:|---:|---:|---:|---:|
| Decision Tree | 92.98% | 90.48% | 90.48% | 90.48% | 0.9246 |
| Random Forest | 96.49% | 100% | 90.48% | 95.00% | 0.9970 |
| Tuned Decision Tree | 96.49% | 100% | 90.48% | 95.00% | 0.9730 |
| Tuned Random Forest | 97.37% | 100% | 92.86% | 96.30% | 0.9974 |

The tuned Random Forest achieved the highest saved test accuracy.

Its recorded recall indicates that three malignant observations
were incorrectly classified as benign.

These results represent a single academic experiment and have
not been independently reproduced.

## Hyperparameter Tuning

GridSearchCV with five-fold cross-validation was used to explore
model configurations using the training data.

### Selected Random Forest Configuration

| Parameter | Value |
|---|---|
| Number of estimators | 200 |
| Maximum depth | 5 |
| Maximum features | sqrt |
| Minimum samples per split | 2 |
| Minimum samples per leaf | 1 |
| Class weight | balanced |

## Feature Importance

Among the most influential features in the tuned Random Forest:

| Feature | Importance |
|---|---:|
| perimeter_worst | 0.1544 |
| area_worst | 0.1400 |
| concave points_worst | 0.1063 |

Feature importance describes the model's use of these variables,
not a causal or clinical relationship.

## Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=python,sklearn" alt="Machine Learning Technologies" />

</div>

| Library | Purpose |
|---|---|
| NumPy | Numerical operations |
| Pandas | Data manipulation |
| Matplotlib | Data visualization |
| Seaborn | Statistical visualization |
| Scikit-learn | Training, tuning and evaluation |
| Jupyter Notebook | Interactive experimentation |

## Project Files

| File | Description |
|---|---|
| [BreastCancer.ipynb](./BreastCancer.ipynb) | Model training, tuning and evaluation |
| [Breast_Cancer_EDA_Analysis.ipynb](./Breast_Cancer_EDA_Analysis.ipynb) | Exploratory data analysis |
| [ML_Abstract.pdf](./ML_Abstract.pdf) | Academic project abstract |

## Running the Notebooks

Install the required Python libraries:

    python -m pip install numpy pandas matplotlib seaborn scikit-learn jupyter

Launch Jupyter Notebook:

    python -m notebook

Open the EDA notebook first, followed by the classification notebook.

The original diagnostic dataset must be obtained separately.
Update the dataset path in each notebook before execution.

## Limitations

- Original diagnostic CSV is not included.
- Saved experimental results have not been independently reproduced.
- Evaluation is based on a limited dataset and a single held-out split.
- External clinical validation has not been performed.
- High experimental accuracy does not establish clinical reliability.

This project is intended exclusively for academic learning and
machine learning experimentation, not medical diagnosis.

## Learning Resources

- [Scikit-learn Documentation](https://scikit-learn.org/stable/)
- [Decision Trees](https://scikit-learn.org/stable/modules/tree.html)
- [Ensemble Methods](https://scikit-learn.org/stable/modules/ensemble.html)
- [Pandas Documentation](https://pandas.pydata.org/docs/)

---

[Back to Machine Learning](../../README.md) | [Portfolio Home](../../../README.md)
