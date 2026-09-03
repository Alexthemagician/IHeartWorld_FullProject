import { Injectable } from '@angular/core';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Newsfeed } from '../common/newsfeed';
import { Observable } from 'rxjs';
import { PostData } from '../common/basepostcomponent';
import { environment } from '../../environments/environment';


@Injectable({
  providedIn: 'root'
})
export class NewpostService {

  private baseUrl = environment.apiBaseUrl + '/userPosts';
  private groupPostUrl = environment.apiBaseUrl + '/groupPosts';

  constructor(private httpClient:HttpClient) { }

  postToNewsFeed(postData: PostData): Observable<any> {
  return this.httpClient.post<any>(this.baseUrl, postData);
}

updateUserPost(editedPostData: PostData): Observable<any> {
  return this.httpClient.put(this.baseUrl + '/' + editedPostData.postId, editedPostData);
}

//Group Posts
postToGroupFeed(postData: PostData): Observable<any> {
  return this.httpClient.post<any>(this.groupPostUrl, postData);
}

updateGroupPost(editedPostData: PostData): Observable<any> {
  return this.httpClient.put(this.groupPostUrl + '/' + editedPostData.postId, editedPostData);
}

getUserByEmail(email: string): Observable<any> {
  return this.httpClient.get<any>(environment.apiBaseUrl + `/user/by-email?email=${encodeURIComponent(email)}`);
}


}
