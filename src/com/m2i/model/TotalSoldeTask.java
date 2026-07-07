package com.m2i.model;

import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class TotalSoldeTask extends RecursiveTask<Double> {

	private static final long serialVersionUID = 1L;
	private final List<Compte> comptes;
	private final int start;
	private final int end;
	private static final int SEUIL = 10;

	public TotalSoldeTask(List<Compte> comptes, int start, int end) {
		this.comptes = comptes;
		this.start = start;
		this.end = end;
	}

	@Override
	protected Double compute() {
		if (end - start <= SEUIL) {
			return comptes.subList(start, end).stream().mapToDouble(Compte::getBalance).sum();
		} else {
			int mid = (start + end) / 2;
			TotalSoldeTask left = new TotalSoldeTask(comptes, start, mid);
			TotalSoldeTask right = new TotalSoldeTask(comptes, mid, end);
			left.fork();
			double rightResult = right.compute();
			double leftResult = left.join();
			return leftResult + rightResult;
		}
	}

	public static double executer(List<Compte> comptes) {
		ForkJoinPool pool = ForkJoinPool.commonPool();
		return pool.invoke(new TotalSoldeTask(comptes, 0, comptes.size()));
	}
}
