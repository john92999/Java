package eleven.mapping.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

public class Question {
	
	@Id
	@Column(name="question_id")
	private Integer id;
	
	private String question;
	
	@OneToMany(cascade=CascadeType.ALL) //One Question has multiple answers, We will write cascade to tightly couple question with answer if question is deleted answer should be deleted and similar to question as well.
	private List<Answer> answerList;
	
	public Question() {
		System.out.println("Zero param constructor of Question");
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public List<Answer> getAnswerList() {
		return answerList;
	}

	public void setAnswerList(List<Answer> answerList) {
		this.answerList = answerList;
	}
	
	@Override
	public String toString() {
		return "Question [id=" + id + ", question=" + question + ", answerList=" + answerList + "]";
	}
	
}
